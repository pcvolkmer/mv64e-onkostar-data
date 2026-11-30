/*
 * This file is part of mv64e-onkostar-data
 *
 * Copyright (C) 2025  Paul-Christian Volkmer
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 *
 */

package dev.pcvolkmer.mv64e.datamapper.mapper;

import dev.pcvolkmer.mv64e.datamapper.PropertyCatalogue;
import dev.pcvolkmer.mv64e.datamapper.datacatalogues.*;
import dev.pcvolkmer.mv64e.datamapper.exceptions.IgnorableMappingException;
import dev.pcvolkmer.mv64e.model.*;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

/**
 * Mapper class to load and map patient data from database table 'dk_dnpm_therapieplan'
 *
 * @author Paul-Christian Volkmer
 * @since 0.1
 */
public class TherapieplanDataMapper implements DataMapper<MtbCarePlan> {

  private final TherapieplanCatalogue therapieplanCatalogue;
  private final RebiopsieCatalogue rebiopsieCatalogue;
  private final ReevaluationCatalogue reevaluationCatalogue;
  private final PropertyCatalogue propertyCatalogue;

  private final EinzelempfehlungProzedurDataMapper einzelempfehlungProzedurDataMapper;
  private final EinzelempfehlungWirkstoffDataMapper einzelempfehlungWirkstoffDataMapper;
  private final EinzelempfehlungStudieDataMapper einzelempfehlungStudieDataMapper;

  public TherapieplanDataMapper(
      final TherapieplanCatalogue therapieplanCatalogue,
      final RebiopsieCatalogue rebiopsieCatalogue,
      final ReevaluationCatalogue reevaluationCatalogue,
      final EinzelempfehlungCatalogue einzelempfehlungCatalogue,
      final MolekulargenuntersuchungCatalogue untersuchungCatalogue,
      final PropertyCatalogue propertyCatalogue) {
    this.therapieplanCatalogue = therapieplanCatalogue;
    this.rebiopsieCatalogue = rebiopsieCatalogue;
    this.reevaluationCatalogue = reevaluationCatalogue;
    this.propertyCatalogue = propertyCatalogue;

    this.einzelempfehlungProzedurDataMapper =
        new EinzelempfehlungProzedurDataMapper(einzelempfehlungCatalogue, therapieplanCatalogue);
    this.einzelempfehlungWirkstoffDataMapper =
        new EinzelempfehlungWirkstoffDataMapper(
            einzelempfehlungCatalogue,
            therapieplanCatalogue,
            untersuchungCatalogue,
            propertyCatalogue);
    this.einzelempfehlungStudieDataMapper =
        new EinzelempfehlungStudieDataMapper(einzelempfehlungCatalogue, therapieplanCatalogue);
  }

  /**
   * Loads and maps a care plan using the database id
   *
   * @param id The database id of the procedure data set
   * @return The loaded Patient data
   */
  @NullMarked
  @Override
  public MtbCarePlan getById(int id) {
    var therapieplanData = therapieplanCatalogue.getById(id);

    var idString = therapieplanData.getString("id");
    var date = therapieplanData.getDate("datum");

    if (null == idString || null == date) {
      throw new IgnorableMappingException("Cannot map id or date for Therapieplan");
    }

    var builder = MtbCarePlan.builder();
    builder
        .id(idString)
        .patient(therapieplanData.getPatientReference())
        .issuedOn(date)
        .histologyReevaluationRequests(getHistologyReevaluationRequests(id));

    var refDnpmKlinikAnamnese = therapieplanData.getString("ref_dnpm_klinikanamnese");
    if (null != refDnpmKlinikAnamnese) {
      builder.rebiopsyRequests(
          getRebiopsyRequest(
              id, Reference.builder().id(refDnpmKlinikAnamnese).type("MTBDiagnosis").build()));
    }

    var boardType = getBoardType(therapieplanData.getString("mtb_typ"));
    if (null == boardType) {
      throw new IgnorableMappingException("Cannot map BoardType for Therapieplan");
    }
    builder.boardType(boardType);

    if (therapieplanData.isTrue("mit_einzelempfehlung")) {
      builder.medicationRecommendations(einzelempfehlungWirkstoffDataMapper.getByParentId(id));
      builder.procedureRecommendations(einzelempfehlungProzedurDataMapper.getByParentId(id));
      builder.studyEnrollmentRecommendations(einzelempfehlungStudieDataMapper.getByParentId(id));
    }

    // Formularfeld "protokollauszug"
    var protokollauszug = therapieplanData.getString("protokollauszug");
    if (null != protokollauszug) {
      builder.notes(List.of(protokollauszug));
    }

    // Formularfeld "target"
    var target = therapieplanData.getString("target");
    // Kein Target
    if ("KT".equals(target)) {
      builder.recommendationsMissingReason(getCarePlanRecommendationsMissingReasonCoding(target));
    }

    // Formularfeld "status_begruendung"
    var statusBegruendung = therapieplanData.getString("status_begruendung");
    if (null != statusBegruendung) {
      builder.noSequencingPerformedReason(
          getCarePlanNoSequencingPerformedReasonCoding(statusBegruendung));
    }

    // Humangenetische Beratung
    if (therapieplanData.isTrue("humangen_beratung")) {
      builder.geneticCounselingRecommendation(
          GeneticCounselingRecommendation.builder()
              .id(therapieplanData.getString("id"))
              .patient(therapieplanData.getPatientReference())
              .issuedOn(therapieplanData.getDate("datum_tk_humangenber"))
              .reason(
                  getGeneticCounselingRecommendationReasonCoding(
                      therapieplanData.getString("humangen_ber_grund"),
                      therapieplanData.getInteger("humangen_ber_grund_propcat_version")))
              .build());
    }

    return builder.build();
  }

  @Nullable
  private MtbCarePlanRecommendationsMissingReasonCoding
      getCarePlanRecommendationsMissingReasonCoding(String value) {
    if (!"KT".equals(value)) {
      return null;
    }

    var resultBuilder =
        MtbCarePlanRecommendationsMissingReasonCoding.builder()
            .code(MtbCarePlanRecommendationsMissingReasonCoding.CodeEnum.NO_TARGET);

    return resultBuilder.build();
  }

  @Nullable
  private CarePlanNoSequencingPerformedReasonCoding getCarePlanNoSequencingPerformedReasonCoding(
      String value) {
    if (value == null
        || !Arrays.stream(CarePlanNoSequencingPerformedReasonCoding.CodeEnum.values())
            .map(CarePlanNoSequencingPerformedReasonCoding.CodeEnum::toString)
            .collect(Collectors.toSet())
            .contains(value)) {
      return null;
    }

    var resultBuilder = CarePlanNoSequencingPerformedReasonCoding.builder();
    try {
      resultBuilder.code(CarePlanNoSequencingPerformedReasonCoding.CodeEnum.fromValue(value));
    } catch (IllegalArgumentException e) {
      return null;
    }

    return resultBuilder.build();
  }

  @Nullable
  private GeneticCounselingRecommendationReasonCoding
      getGeneticCounselingRecommendationReasonCoding(
          @Nullable String value, @Nullable Integer version) {
    if (value == null
        || version == null
        || !Arrays.stream(GeneticCounselingRecommendationReasonCoding.CodeEnum.values())
            .map(GeneticCounselingRecommendationReasonCoding.CodeEnum::toString)
            .collect(Collectors.toSet())
            .contains(value)) {
      return null;
    }

    var resultBuilder =
        GeneticCounselingRecommendationReasonCoding.builder()
            .system("dnpm-dip/mtb/recommendation/genetic-counseling/reason");
    try {
      resultBuilder.code(GeneticCounselingRecommendationReasonCoding.CodeEnum.fromValue(value));
      resultBuilder.display(propertyCatalogue.getByCodeAndVersion(value, version).getShortdesc());
    } catch (IllegalArgumentException e) {
      return null;
    }

    return resultBuilder.build();
  }

  @NullMarked
  private List<MtbCarePlanRebiopsyRequestsInner> getRebiopsyRequest(
      int parentId, Reference diagnosisReference) {
    return this.rebiopsieCatalogue.getAllByParentId(parentId).stream()
        .map(
            resultSet ->
                MtbCarePlanRebiopsyRequestsInner.builder()
                    .id(resultSet.getString("id"))
                    .patient(resultSet.getPatientReference())
                    .issuedOn(resultSet.getDate("datum"))
                    .tumorEntity(diagnosisReference)
                    .build())
        .filter(Objects::nonNull)
        .collect(Collectors.toList());
  }

  private List<MtbCarePlanHistologyReevaluationRequestsInner> getHistologyReevaluationRequests(
      int parentId) {
    return this.reevaluationCatalogue.getAllByParentId(parentId).stream()
        .map(
            resultSet ->
                MtbCarePlanHistologyReevaluationRequestsInner.builder()
                    .id(resultSet.getString("id"))
                    .patient(resultSet.getPatientReference())
                    .issuedOn(resultSet.getDate("datum"))
                    .specimen(
                        Reference.builder().id(resultSet.getString("ref_molekulargenetik")).build())
                    .build())
        .collect(Collectors.toList());
  }

  private CarePlanBoardTypeCoding getBoardType(String boardType) {
    final var builder = CarePlanBoardTypeCoding.builder().system("dnpm-dip/careplan/board-type");

    if (null == boardType) {
      return null;
    }

    switch (boardType) {
      case "I":
        return builder
            .code(CarePlanBoardTypeCoding.CodeEnum.INDICATION_BOARD)
            .display("Indikationsbesprechung")
            .build();
      case "B":
        return builder
            .code(CarePlanBoardTypeCoding.CodeEnum.THERAPY_BOARD)
            .display("Befundbesprechung")
            .build();
    }

    return null;
  }
}
