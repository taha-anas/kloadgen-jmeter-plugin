package com.sngular.kloadgen.serializer;

import org.apache.avro.Conversions;
import org.apache.avro.data.TimeConversions;
import org.apache.avro.generic.GenericData;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class AvroSerializersUtil {

  private static volatile boolean conversionsSetup = false;

  private AvroSerializersUtil() {
  }

  public static void setupLogicalTypesConversion() {
    // Only setup once to avoid adding duplicate conversions
    if (conversionsSetup) {
      return;
    }

    synchronized (AvroSerializersUtil.class) {
      if (conversionsSetup) {
        return;
      }

      final var genericData = GenericData.get();

      genericData.addLogicalTypeConversion(new TimeConversions.DateConversion());
      genericData.addLogicalTypeConversion(new TimeConversions.LocalTimestampMicrosConversion());
      genericData.addLogicalTypeConversion(new TimeConversions.LocalTimestampMillisConversion());
      genericData.addLogicalTypeConversion(new TimeConversions.TimeMicrosConversion());
      genericData.addLogicalTypeConversion(new TimeConversions.TimeMillisConversion());
      genericData.addLogicalTypeConversion(new TimeConversions.TimestampMicrosConversion());
      genericData.addLogicalTypeConversion(new TimeConversions.TimestampMillisConversion());

      genericData.addLogicalTypeConversion(new Conversions.DecimalConversion());
      genericData.addLogicalTypeConversion(new Conversions.UUIDConversion());

      conversionsSetup = true;
    }
  }


}
