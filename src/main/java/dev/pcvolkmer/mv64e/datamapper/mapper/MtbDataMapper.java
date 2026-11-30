/*
 * This file is part of mv64e-onkostar-data
 *
 * Copyright (C) 2026  Paul-Christian Volkmer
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

import static dev.pcvolkmer.mv64e.datamapper.mapper.exceptionhandler.TryAndLog.tryAndLogWithResult;

import dev.pcvolkmer.mv64e.datamapper.PropertyCatalogue;
import dev.pcvolkmer.mv64e.datamapper.datacatalogues.*;
import dev.pcvolkmer.mv64e.datamapper.exceptions.DataAccessException;
import dev.pcvolkmer.mv64e.model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.sql.DataSource;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Mapper class to load and map Mtb files from the database
 *
 * @author Paul-Christian Volkmer
 * @since 0.1
 */
public class MtbDataMapper implements DataMapper<PatientRecord> {

  private final Logger logger = LoggerFactory.getLogger(this.getClass());

  private final DataCatalogueFactory catalogueFactory;
  private final PropertyCatalogue propertyCatalogue;

  private TumorCellContentMethodCoding.CodeEnum tumorCellContentMethod;

  // In Würzburg immer histologisch!
  MtbDataMapper(final JdbcTemplate jdbcTemplate) {
    this(jdbcTemplate, TumorCellContentMethodCoding.CodeEnum.HISTOLOGIC);
  }

  MtbDataMapper(
      final JdbcTemplate jdbcTemplate,
      final TumorCellContentMethodCoding.CodeEnum tumorCellContentMethod) {
    this(
        DataCatalogueFactory.initialize(jdbcTemplate),
        PropertyCatalogue.initialize(jdbcTemplate),
        tumorCellContentMethod);
  }

  MtbDataMapper(
      final DataCatalogueFactory dataCatalogueFactory,
      final PropertyCatalogue propertyCatalogue,
      final TumorCellContentMethodCoding.CodeEnum tumorCellContentMethod) {
    this.catalogueFactory = dataCatalogueFactory;
    this.propertyCatalogue = propertyCatalogue;
    this.tumorCellContentMethod = tumorCellContentMethod;
  }

  /**
   * Create instance of the mapper class using default configuration
   *
   * @param dataSource The datasource to be used
   * @return The initialized mapper
   */
  @NullMarked
  public static MtbDataMapper create(final DataSource dataSource) {
    return new MtbDataMapper(new JdbcTemplate(dataSource));
  }

  /**
   * Create instance of the mapper class using default configuration
   *
   * @param jdbcTemplate The Spring JdbcTemplate to be used
   * @return The initialized mapper
   */
  @NullMarked
  public static MtbDataMapper create(final JdbcTemplate jdbcTemplate) {
    return new MtbDataMapper(jdbcTemplate);
  }

  /**
   * Create an instance of the mapper class
   *
   * @param dataSource The datasource to be used
   * @param tumorCellContentMethod Tumor cell count method
   * @return The initialized mapper
   */
  @NullMarked
  public static MtbDataMapper create(
      final DataSource dataSource,
      final TumorCellContentMethodCoding.CodeEnum tumorCellContentMethod) {
    return new MtbDataMapper(new JdbcTemplate(dataSource), tumorCellContentMethod);
  }

  /**
   * Create instance of the mapper class
   *
   * @param jdbcTemplate The Spring JdbcTemplate to be used
   * @param tumorCellContentMethod Tumor cell count method
   * @return The initialized mapper
   */
  @NullMarked
  public static MtbDataMapper create(
      final JdbcTemplate jdbcTemplate,
      final TumorCellContentMethodCoding.CodeEnum tumorCellContentMethod) {
    return new MtbDataMapper(jdbcTemplate, tumorCellContentMethod);
  }

  /**
   * Sets tumor cell content method to be used. If not set, HISTOLOGIC will be used.
   *
   * @param tumorCellContentMethod The tumor cell content method to be used
   * @return Instance of MtbDataMapper with enabled filter.
   */
  @NullMarked
  public MtbDataMapper tumorCellContentMethod(
      TumorCellContentMethodCoding.CodeEnum tumorCellContentMethod) {
    this.tumorCellContentMethod = tumorCellContentMethod;
    return this;
  }

  /**
   * Loads and maps a Mtb file using the root procedures database id
   *
   * @param kpaId The database id of the root procedure data set
   * @return The loaded Mtb file
   */
  @Override
  @NullMarked
  public PatientRecord getById(int kpaId) {
    var kpaCatalogue = catalogueFactory.catalogue(KpaCatalogue.class);
    var patientDataMapper =
        new PatientDataMapper(catalogueFactory.catalogue(PatientCatalogue.class));
    var kpaPatientDataMapper = new KpaPatientDataMapper(kpaCatalogue, propertyCatalogue);
    var diagnosisDataMapper =
        new KpaDiagnosisDataMapper(
            kpaCatalogue,
            catalogueFactory.catalogue(HistologieCatalogue.class),
            catalogueFactory.catalogue(TumorausbreitungCatalogue.class),
            catalogueFactory.catalogue(TumorgradingCatalogue.class),
            catalogueFactory.catalogue(KeimbahndiagnoseCatalogue.class),
            propertyCatalogue);
    var mtbEpisodeDataMapper = new MtbEpisodeDataMapper(kpaCatalogue);
    var prozedurMapper =
        new KpaProzedurDataMapper(
            catalogueFactory.catalogue(ProzedurCatalogue.class), propertyCatalogue);
    var kpaTherapielinieMapper =
        new KpaTherapielinieDataMapper(
            catalogueFactory.catalogue(TherapielinieCatalogue.class), propertyCatalogue);
    var kpaEcogMapper = new KpaEcogDataMapper(catalogueFactory.catalogue(EcogCatalogue.class));

    var einzelempfehlungCatalogue = catalogueFactory.catalogue(EinzelempfehlungCatalogue.class);
    var therapieplanCatalogue = catalogueFactory.catalogue(TherapieplanCatalogue.class);
    var therapieplanDataMapper =
        new TherapieplanDataMapper(
            therapieplanCatalogue,
            catalogueFactory.catalogue(RebiopsieCatalogue.class),
            catalogueFactory.catalogue(ReevaluationCatalogue.class),
            einzelempfehlungCatalogue,
            catalogueFactory.catalogue(MolekulargenuntersuchungCatalogue.class),
            propertyCatalogue);

    var verwandteDataMapper =
        new KpaVerwandteDataMapper(catalogueFactory.catalogue(VerwandteCatalogue.class));

    var molekulargenetikCatalogue = catalogueFactory.catalogue(MolekulargenetikCatalogue.class);
    var molekulargenetikToSpecimenDataMapper =
        new MolekulargenetikToSpecimenDataMapper(
            molekulargenetikCatalogue,
            therapieplanCatalogue,
            catalogueFactory.catalogue(RebiopsieCatalogue.class),
            catalogueFactory.catalogue(ReevaluationCatalogue.class),
            einzelempfehlungCatalogue,
            catalogueFactory.catalogue(VorbefundeCatalogue.class),
            catalogueFactory.catalogue(HistologieCatalogue.class));

    var pathologiebefundCatalogue = catalogueFactory.catalogue(PathologiebefundCatalogue.class);
    var pathologiebefundToSpecimenDataMapper =
        new PathologiebefundToSpecimenDataMapper(
            pathologiebefundCatalogue, catalogueFactory.catalogue(HistologieCatalogue.class));

    var molekulargenetikNgsDataMapper =
        new MolekulargenetikNgsDataMapper(
            molekulargenetikCatalogue,
            catalogueFactory.catalogue(MolekulargenuntersuchungCatalogue.class),
            propertyCatalogue,
            tumorCellContentMethod);
    var molekulargenetikMsiDataMapper =
        new MolekulargenetikMsiDataMapper(
            catalogueFactory.catalogue(MolekulargenMsiCatalogue.class));

    var kpaVorbefundeDataMapper =
        new KpaVorbefundeDataMapper(
            catalogueFactory.catalogue(VorbefundeCatalogue.class),
            molekulargenetikCatalogue,
            propertyCatalogue);

    var kpaHistologieDataMapper =
        new KpaHistologieDataMapper(
            catalogueFactory.catalogue(HistologieCatalogue.class),
            molekulargenetikCatalogue,
            pathologiebefundCatalogue,
            propertyCatalogue);

    var consentMvDataMapper =
        new ConsentMvDataMapper(
            catalogueFactory.catalogue(ConsentMvCatalogue.class),
            catalogueFactory.catalogue(ConsentMvVerlaufCatalogue.class));

    var followUpTherapielinieMapper =
        new FollowUpTherapielinieDataMapper(
            catalogueFactory.catalogue(TherapielinieCatalogue.class),
            einzelempfehlungCatalogue,
            therapieplanCatalogue,
            propertyCatalogue);

    var followUpDataMapper =
        new FollowUpDataMapper(catalogueFactory.catalogue(FollowUpCatalogue.class));

    var followUpClaimMapper =
        new FollowUpClaimMapper(catalogueFactory.catalogue(FollowUpCatalogue.class));

    var followUpClaimResponseMapper =
        new FollowUpClaimResponseMapper(catalogueFactory.catalogue(FollowUpCatalogue.class));

    var followUpResponseBefundMapper =
        new FollowUpResponseBefundMapper(
            catalogueFactory.catalogue(FollowUpCatalogue.class),
            catalogueFactory.catalogue(TherapielinieCatalogue.class));

    var followUpEcogMapper =
        new FollowUpEcogDataMapper(catalogueFactory.catalogue(FollowUpCatalogue.class));

    var resultBuilder = PatientRecord.builder();

    try {
      var kpaPatient = kpaPatientDataMapper.getById(kpaId);
      var patient = patientDataMapper.getById(Integer.parseInt(kpaPatient.getId()));
      kpaPatient.setId(patient.getId());
      kpaPatient.setAddress(patient.getAddress());

      if (null == kpaPatient.getDateOfDeath() && null != patient.getDateOfDeath()) {
        kpaPatient.setDateOfDeath(patient.getDateOfDeath());
      }

      var specimens = new ArrayList<TumorSpecimen>();

      tryAndLogWithResult(() -> diagnosisDataMapper.getById(kpaId))
          .andTryWithResult(
              diagnosis -> {
                // DNPM Klinik/Anamnese
                resultBuilder.diagnoses(List.of(diagnosis));
                return diagnosis;
              })
          .andTryWithResult(
              diagnosis ->
                  molekulargenetikToSpecimenDataMapper.getAllByKpaId(
                      kpaId,
                      Reference.builder().id(diagnosis.getId()).type("MTBDiagnosis").build()))
          .andTry(specimens::addAll);

      tryAndLogWithResult(() -> diagnosisDataMapper.getById(kpaId))
          .andTryWithResult(
              diagnosis -> {
                // DNPM Klinik/Anamnese
                resultBuilder.diagnoses(List.of(diagnosis));
                return diagnosis;
              })
          .andTryWithResult(
              diagnosis ->
                  pathologiebefundToSpecimenDataMapper.getAllByKpaId(
                      kpaId,
                      Reference.builder().id(diagnosis.getId()).type("MTBDiagnosis").build()))
          .andTry(specimens::addAll);

      resultBuilder.specimens(specimens);

      final var followUpIds =
          catalogueFactory.catalogue(FollowUpCatalogue.class).getByKpaId(kpaId).stream()
              .distinct()
              .collect(Collectors.toList());

      var followUps =
          followUpIds.stream()
              .map(followUpDataMapper::getById)
              .filter(Objects::nonNull)
              .collect(Collectors.toList());

      var claims =
          followUpIds.stream()
              .map(id -> tryAndLogWithResult(() -> followUpClaimMapper.getById(id)).okOrNull())
              .filter(Objects::nonNull)
              .distinct()
              .collect(Collectors.toList());

      var claimResponses =
          followUpIds.stream()
              .map(
                  id ->
                      tryAndLogWithResult(() -> followUpClaimResponseMapper.getById(id)).okOrNull())
              .filter(Objects::nonNull)
              .distinct()
              .collect(Collectors.toList());

      var systemicTherapies =
          new TherapiehistorieDataMapper(
                  followUpTherapielinieMapper,
                  therapieplanCatalogue,
                  einzelempfehlungCatalogue,
                  catalogueFactory.catalogue(FollowUpCatalogue.class),
                  catalogueFactory.catalogue(TherapielinieCatalogue.class))
              .getById(kpaId);

      var studyInclusions =
          new StudieneinschlusshistorieDataMapper(
                  catalogueFactory.catalogue(StudieneinschlussCatalogue.class),
                  therapieplanCatalogue,
                  einzelempfehlungCatalogue,
                  catalogueFactory.catalogue(FollowUpCatalogue.class),
                  propertyCatalogue)
              .getById(kpaId);

      var responses =
          followUpIds.stream()
              .map(
                  id ->
                      tryAndLogWithResult(() -> followUpResponseBefundMapper.getById(id))
                          .okOrNull())
              .filter(Objects::nonNull)
              .distinct()
              .collect(Collectors.toList());

      final var somaticNgsReports =
          molekulargenetikNgsDataMapper.getAllByKpaIdWithHisto(
              kpaId, kpaHistologieDataMapper.getMolGenIdsFromHistoOfTypeSequence(kpaId));

      var msiFindings =
          somaticNgsReports.stream()
              .map(ngs -> Integer.parseInt(ngs.getId()))
              .flatMap(ngsId -> molekulargenetikMsiDataMapper.getByParentId(ngsId).stream())
              .filter(msi -> msi.getInterpretation() != null); // always filter incomplete MSI
      // as not needed for MVH and
      // interpretation not
      // implemented

      var performanceStatus =
          Stream.concat(
                  kpaEcogMapper.getByParentId(kpaId).stream(),
                  followUpIds.stream().map(followUpEcogMapper::getById))
              .filter(Objects::nonNull)
              .distinct()
              .collect(Collectors.toList());

      resultBuilder
          .patient(kpaPatient)
          .episodesOfCare(List.of(mtbEpisodeDataMapper.getById(kpaId)))
          .performanceStatus(performanceStatus)
          .familyMemberHistories(verwandteDataMapper.getByParentId(kpaId))
          // Vorbefunde
          .priorDiagnosticReports(kpaVorbefundeDataMapper.getByParentId(kpaId))
          // Histologie-Berichte
          .histologyReports(kpaHistologieDataMapper.getByParentId(kpaId))
          // DNPM Therapieplan
          .carePlans(
              therapieplanCatalogue.getByKpaId(kpaId).stream()
                  .map(therapieplanDataMapper::getById)
                  .collect(Collectors.toList()))
          // NGS Berichte
          .ngsReports(somaticNgsReports)
          // MSI Befunde
          .msiFindings(msiFindings.collect(Collectors.toList()))
          // FollowUps mit Claims und Claim Responses
          .followUps(followUps.isEmpty() ? null : followUps)
          .claims(claims.isEmpty() ? null : claims)
          .claimResponses(claimResponses.isEmpty() ? null : claimResponses)
          // Therapie-Verlaufsdokumentation
          .systemicTherapies(systemicTherapies.isEmpty() ? null : systemicTherapies)
          // Studieneinschluss-Verlaufsdokumentation
          .studyInclusions(studyInclusions.isEmpty() ? null : studyInclusions)
          // Response Befunde
          .responses(responses.isEmpty() ? null : responses);

      tryAndLogWithResult(() -> prozedurMapper.getByParentId(kpaId))
          .ok()
          .ifPresent(resultBuilder::guidelineProcedures);

      tryAndLogWithResult(() -> kpaTherapielinieMapper.getByParentId(kpaId))
          .ok()
          .ifPresent(resultBuilder::guidelineTherapies);

      var metadataBuilder = MvhMetadata.builder().type(MvhSubmissionType.INITIAL).transferTAN("");

      var consentId = kpaCatalogue.getById(kpaId).getInteger("consentmv64e");
      var reasonMissingResearchConsent =
          kpaCatalogue.getById(kpaId).getString("grundkeinbroadconsent");

      // Consent - as far as present
      if (null != consentId) {
        metadataBuilder.modelProjectConsent(consentMvDataMapper.getById(consentId));
      }

      // Reason for missing research consent
      if (null != reasonMissingResearchConsent && !reasonMissingResearchConsent.isBlank()) {
        try {
          metadataBuilder.reasonResearchConsentMissing(
              BroadConsentReasonMissing.fromValue(reasonMissingResearchConsent));
        } catch (IllegalArgumentException e) {
          logger.warn(
              "A reason for missing research consent is set but cannot be used: '{}'",
              reasonMissingResearchConsent);
        }
      }

      if (null != consentId
          || (null != reasonMissingResearchConsent && !reasonMissingResearchConsent.isBlank())) {
        resultBuilder.metadata(metadataBuilder.build());
      }
    } catch (DataAccessException e) {
      logger.error("Error while getting Mtb.", e);
      throw e;
    }

    return resultBuilder.build();
  }

  /**
   * Loads and maps a Mtb file using the case id
   *
   * @param caseId The case id
   * @return The loaded Mtb file
   */
  @NullMarked
  public PatientRecord getByCaseId(@Nullable String caseId) {
    if (null == caseId || caseId.isBlank()) {
      throw new IllegalArgumentException("The Case ID must not be null or empty");
    }

    return this.getById(
        this.catalogueFactory.catalogue(KpaCatalogue.class).getProcedureIdByCaseId(caseId));
  }

  /**
   * Loads and maps a Mtb file using the patient id and tumor id
   *
   * @param patientId The patients id (not database id)
   * @param tumorId The tumor identification
   * @return The loaded Mtb file
   */
  @NullMarked
  public PatientRecord getLatestByPatientIdAndTumorId(@Nullable String patientId, int tumorId) {
    if (null == patientId || patientId.isBlank()) {
      throw new IllegalArgumentException("The Patient ID must not be null or empty");
    }

    return this.getById(
        this.catalogueFactory
            .catalogue(KpaCatalogue.class)
            .getLatestProcedureIdByPatientIdAndTumor(patientId, tumorId));
  }
}
