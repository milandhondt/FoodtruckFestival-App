package util;

import static util.initFormatter.DATE_FORMATTER;

import java.io.IOException;
import java.time.LocalDate;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

public class DateDeserializer extends JsonDeserializer<LocalDate> {

	@Override
	public LocalDate deserialize(JsonParser p, DeserializationContext ctxt)
			throws IOException, JsonProcessingException {
		String valueAsString = p.getValueAsString();
		if (valueAsString == null || valueAsString.isBlank()) {
			return null;
		}
		return LocalDate.parse(valueAsString, DATE_FORMATTER);
	}
}
