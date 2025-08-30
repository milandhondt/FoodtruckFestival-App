package util;

import static util.initFormatter.TIME_FORMATTER;

import java.io.IOException;
import java.time.LocalTime;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

public class TimeDeserializer extends JsonDeserializer<LocalTime> {

	@Override
	public LocalTime deserialize(JsonParser p, DeserializationContext ctxt)
			throws IOException, JsonProcessingException {
		String valueAsString = p.getValueAsString();
		if (valueAsString == null || valueAsString.isBlank()) {
			return null;
		}
		return LocalTime.parse(valueAsString, TIME_FORMATTER);
	}
}