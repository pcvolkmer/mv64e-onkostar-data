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

import dev.pcvolkmer.mv64e.datamapper.ResultSet;
import dev.pcvolkmer.mv64e.datamapper.datacatalogues.ConsentMvCatalogue;
import dev.pcvolkmer.mv64e.datamapper.datacatalogues.ConsentMvVerlaufCatalogue;
import dev.pcvolkmer.mv64e.model.*;
import java.util.*;
import java.util.stream.Collectors;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

/**
 * Mapper class to load and map diagnosis data from database table 'dk_dnpm_consentmv'
 *
 * @author Paul-Christian Volkmer
 * @since 0.1
 */
public class ConsentMvDataMapper implements DataMapper<MvhMetadataModelProjectConsent> {

  private final ConsentMvVerlaufCatalogue consentMvVerlaufCatalogue;

  @SuppressWarnings("unused")
  public ConsentMvDataMapper(
      final ConsentMvCatalogue catalogue,
      final ConsentMvVerlaufCatalogue consentMvVerlaufCatalogue) {
    this.consentMvVerlaufCatalogue = consentMvVerlaufCatalogue;
  }

  /**
   * Loads and maps consent data using the consent form database id
   *
   * @param id The database id of the procedure data set
   * @return The loaded Consent data
   */
  @Nullable
  @Override
  public MvhMetadataModelProjectConsent getById(int id) {
    try {
      var builder = MvhMetadataModelProjectConsent.builder();
      builder.version(getLatestVersion(id)).provisions(getProvisions(id));
      return builder.build();
    } catch (Exception e) {
      return null;
    }
  }

  @NullMarked
  private static Comparator<ResultSet> getResultSetDateComparator() {
    return (rs1, rs2) -> {
      var date1 = rs1.getDate("date");
      var date2 = rs2.getDate("date");
      if (null == date1 || null == date2) {
        return 0;
      }
      return date2.compareTo(date1);
    };
  }

  private String getLatestVersion(int id) {
    return consentMvVerlaufCatalogue.getAllByParentId(id).stream()
        .filter(consent -> null != consent.getDate("date"))
        .sorted(getResultSetDateComparator())
        .map(resultSet -> resultSet.getString("version"))
        .filter(Objects::nonNull)
        .findFirst()
        .orElse("");
  }

  @NullMarked
  private List<MvhMetadataModelProjectConsentProvisionsInner> getProvisions(final int id) {
    var result = new ArrayList<MvhMetadataModelProjectConsentProvisionsInner>();

    var all =
        consentMvVerlaufCatalogue.getAllByParentId(id).stream()
            .filter(consent -> null != consent.getDate("date"))
            .sorted(getResultSetDateComparator())
            .collect(Collectors.toList());

    var latest = all.stream().findFirst();
    if (latest.isEmpty()) {
      return result;
    }

    all.stream()
        .filter(
            rs -> {
              var sequencing = rs.getString("sequencing");
              return null != sequencing && !sequencing.isBlank();
            })
        .findFirst()
        .ifPresent(
            rs ->
                result.add(
                    MvhMetadataModelProjectConsentProvisionsInner.builder()
                        .date(rs.getDate("date"))
                        .purpose(ModelProjectConsentPurpose.SEQUENCING)
                        .type(
                            ConsentProvisionType.PERMIT
                                    .toString()
                                    .equals(rs.getString("sequencing"))
                                ? ConsentProvisionType.PERMIT
                                : ConsentProvisionType.DENY)
                        .build()));

    all.stream()
        .filter(
            rs -> {
              var caseidentification = rs.getString("caseidentification");
              return null != caseidentification && !caseidentification.isBlank();
            })
        .findFirst()
        .ifPresent(
            rs ->
                result.add(
                    MvhMetadataModelProjectConsentProvisionsInner.builder()
                        .date(rs.getDate("date"))
                        .purpose(ModelProjectConsentPurpose.CASE_IDENTIFICATION)
                        .type(
                            ConsentProvisionType.PERMIT
                                    .toString()
                                    .equals(rs.getString("caseidentification"))
                                ? ConsentProvisionType.PERMIT
                                : ConsentProvisionType.DENY)
                        .build()));

    all.stream()
        .filter(
            rs -> {
              var reidentification = rs.getString("reidentification");
              return null != reidentification && !reidentification.isBlank();
            })
        .findFirst()
        .ifPresent(
            rs ->
                result.add(
                    MvhMetadataModelProjectConsentProvisionsInner.builder()
                        .date(rs.getDate("date"))
                        .purpose(ModelProjectConsentPurpose.REIDENTIFICATION)
                        .type(
                            ConsentProvisionType.PERMIT
                                    .toString()
                                    .equals(rs.getString("reidentification"))
                                ? ConsentProvisionType.PERMIT
                                : ConsentProvisionType.DENY)
                        .build()));

    return result;
  }
}
