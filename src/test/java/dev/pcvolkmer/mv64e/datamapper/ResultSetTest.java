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

package dev.pcvolkmer.mv64e.datamapper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import dev.pcvolkmer.mv64e.datamapper.exceptions.DataAccessException;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import org.junit.jupiter.api.Test;

class ResultSetTest {

  @Test
  void shouldReturnStringValues() {
    var data = getTestData();

    assertThat(data.getString("null")).isNull();
    assertThat(data.getString("string")).isEqualTo("TestString");
    assertThat(data.getString("int")).isEqualTo("42");
  }

  @Test
  void shouldReturnIntegerValues() {
    var data = getTestData();

    assertThat(data.getInteger("int")).isEqualTo(42);
  }

  @Test
  void shouldReturnLongValues() {
    var data = getTestData();

    assertThat(data.getLong("int")).isEqualTo(42L);
  }

  @Test
  void shouldReturnDoubleValues() {
    var data = getTestData();

    assertThat(data.getDouble("int")).isEqualTo(42);
  }

  @Test
  void shouldReturnDateValues() {
    var data = getTestData();

    assertThat(data.getDate("date"))
        .isEqualTo(new Date(Date.from(Instant.parse("2025-06-21T00:00:00Z")).getTime()));
  }

  @Test
  void shouldReturnSqlDateAtUtcMidnightInNonUtcTimezone() {
    var originalTimeZone = TimeZone.getDefault();
    try {
      TimeZone.setDefault(TimeZone.getTimeZone("Europe/Berlin"));
      var date = Date.valueOf(LocalDate.of(2025, 6, 21));

      assertThat(ResultSet.from(Map.of("date", date)).getDate("date"))
          .isEqualTo(java.util.Date.from(Instant.parse("2025-06-21T00:00:00Z")));
    } finally {
      TimeZone.setDefault(originalTimeZone);
    }
  }

  @Test
  void shouldHandleUnparsableValues() {
    final var ex =
        assertThrows(
            IllegalArgumentException.class,
            () -> ResultSet.from(Map.of("date", "2025-06-xx")).getDate("date"));

    assertThat(ex).hasMessage("Cannot convert 2025-06-xx to Date");
  }

  @Test
  void shouldHandleParsableValues() {
    assertThat(ResultSet.from(Map.of("date", "2025-06-21")).getDate("date"))
        .isEqualTo(java.util.Date.from(Instant.parse("2025-06-21T00:00:00Z")));
  }

  @Test
  void shouldHandleNullDateValues() {
    assertThat(ResultSet.from(java.util.Collections.singletonMap("date", null)).getDate("date"))
        .isNull();
  }

  @Test
  void shouldApplyDateConsumerToTimestamp() {
    var timestamp = Timestamp.from(Instant.parse("2025-06-21T12:34:56Z"));
    List<java.util.Date> results = new ArrayList<>();

    ResultSet.from(Map.of("date", timestamp))
        .ifValueNotNull("date", java.util.Date.class, results::add);

    assertThat(results).containsExactly(new java.util.Date(timestamp.getTime()));
  }

  @Test
  void shouldHandleBooleanValues() {
    var data = getTestData();

    assertTrue(data.isTrue("true"));
    assertFalse(data.isTrue("false"));
  }

  @Test
  void shouldReturnIfNullValue() {
    var data = getTestData();

    assertFalse(data.isNull("string"));
    assertTrue(data.isNull("null"));
  }

  @Test
  void shouldApplyConsumerOrSilentlyFail() {
    var data = getTestData();
    List<Object> results = new ArrayList<>();

    data.ifValueNotNull("string", String.class, results::add);
    data.ifValueNotNull("int", Integer.class, results::add);
    data.ifValueNotNull("date", java.util.Date.class, results::add);
    data.ifValueNotNull("true", Boolean.class, results::add);
    data.ifValueNotNull("false", Boolean.class, results::add);
    // Ignore this null value
    data.ifValueNotNull("null", Boolean.class, results::add);

    assertThat(results)
        .containsExactly(
            "TestString", 42, Date.from(Instant.parse("2025-06-21T00:00:00Z")), true, false);
  }

  @Test
  void shouldThrowExceptionIfValueIsNull() {
    var data = getTestData();

    var e =
        assertThrows(
            DataAccessException.class,
            () ->
                data.ifValueNotNull(
                    "null", String.class, value -> {}, new DataAccessException("TestException")));

    assertThat(e).hasMessage("TestException");
  }

  @Test
  void shouldNotThrowExceptionIfNonNullIsRequired() {
    var data = getTestData();

    try {
      data.requireNotNull("string");
    } catch (NullPointerException e) {
      fail("Expected no exception, but got: " + e.getMessage());
    }
  }

  @Test
  void shouldThrowExceptionIfNonNullValueIsRequired() {
    var data = getTestData();

    var e = assertThrows(NullPointerException.class, () -> data.requireNotNull("null"));

    assertThat(e).hasMessage("Column 'null' is null");
  }

  @Test
  void shouldThrowExceptionIfAnyNonNullValueIsRequired() {
    var data = getTestData();

    var e =
        assertThrows(NullPointerException.class, () -> data.requireAllNotNull("string", "null"));

    assertThat(e).hasMessage("Column 'null' is null");
  }

  @Test
  void shouldNotThrowExceptionIfPropertyIsPresent() {
    var data = getTestData();

    List<Object> results = new ArrayList<>();

    data.ifPropertyNotNull(
        "evidenzlevel",
        String.class,
        (value, version) -> {
          results.add(value);
          results.add(version);
        },
        new DataAccessException("TestException"));

    assertThat(results).containsExactly("1", 1234);
  }

  @Test
  void shouldThrowExceptionIfPropertyIsNull() {
    var data = getTestData();

    var e =
        assertThrows(
            DataAccessException.class,
            () ->
                data.ifPropertyNotNull(
                    "null",
                    String.class,
                    (value, version) -> {},
                    new DataAccessException("TestException")));

    assertThat(e).hasMessage("TestException");
  }

  @Test
  void shouldAcceptPropertyVersion() {
    var data = ResultSet.from(Map.of("property", "value", "property_propcat_version", 123));
    List<Object> results = new ArrayList<>();

    data.ifPropertyNotNull(
        "property",
        String.class,
        (value, version) -> {
          results.add(value);
          results.add(version);
        },
        new DataAccessException("TestException"));

    assertThat(results).containsExactly("value", 123);
  }

  @Test
  void shouldRejectInvalidNonPropertyVersion() {
    // Missing propcat_version column!
    var data = ResultSet.from(Map.of("property", "value"));

    var e =
        assertThrows(
            DataAccessException.class,
            () ->
                data.ifPropertyNotNull(
                    "property",
                    String.class,
                    (value, version) -> {},
                    new DataAccessException("TestException")));

    assertThat(e).hasMessage("TestException");
  }

  @Test
  void shouldRejectInvalidNonNullPropertyVersion() {
    var data = ResultSet.from(Map.of("property", "value", "property_propcat_version", "invalid"));

    var e =
        assertThrows(
            IllegalArgumentException.class,
            () ->
                data.ifPropertyNotNull(
                    "property",
                    String.class,
                    (value, version) -> {},
                    new DataAccessException("TestException")));

    assertThat(e).hasMessage("Cannot convert class java.lang.String to Integer");
  }

  @Test
  void shouldNotThrowExceptionIfValueIsNull() {
    var data = getTestData();
    List<Object> results = new ArrayList<>();

    data.ifValueNotNull(
        "string", String.class, results::add, new DataAccessException("TestException"));

    assertThat(results).hasSize(1);
    assertThat(results.get(0)).isEqualTo("TestString");
  }

  @Test
  void shouldGetProcedureId() {
    var data = getTestData();
    assertThat(data.getId()).isEqualTo(22);
  }

  @Test
  void shouldGetParentProcedureId() {
    var data = getTestData();
    assertThat(data.getParentId()).isEqualTo(11);
  }

  static ResultSet getTestData() {
    return ResultSet.from(
        Map.of(
            "string",
            "TestString",
            "int",
            42,
            "date",
            new Date(Date.from(Instant.parse("2025-06-21T02:00:00Z")).getTime()),
            "true",
            1,
            "false",
            0,
            "id",
            22,
            "hauptprozedur_id",
            11,
            "evidenzlevel",
            "1",
            "evidenzlevel_propcat_version",
            1234));
  }
}
