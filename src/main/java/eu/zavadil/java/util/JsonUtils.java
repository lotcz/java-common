package eu.zavadil.java.util;

import com.fasterxml.jackson.annotation.JsonInclude;
import eu.zavadil.java.caching.Lazy;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.MapperFeature;
import tools.jackson.databind.json.JsonMapper;

import java.util.function.Supplier;

public class JsonUtils {

	public static JsonMapper createObjectMapper() {
		return JsonMapper.builder()
			.disable(MapperFeature.SORT_PROPERTIES_ALPHABETICALLY)
			.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
			.changeDefaultPropertyInclusion(incl ->
				incl.withValueInclusion(JsonInclude.Include.NON_NULL))
			.build();
	}

	public static Supplier<JsonMapper> defaultMapper = new Lazy<>(JsonUtils::createObjectMapper);

	public static <T> String toJson(T object) {
		try {
			return defaultMapper.get().writeValueAsString(object);
		} catch (Exception e) {
			throw new RuntimeException("Error when converting object to JSON.", e);
		}
	}

	public static <T> T fromJson(String json, Class<T> clazz) {
		if (StringUtils.isEmpty(json)) return null;
		try {
			return defaultMapper.get().readValue(json, clazz);
		} catch (Exception e) {
			throw new RuntimeException("Error when converting JSON to object.", e);
		}
	}

	public static <T> T fromJson(String json, TypeReference<T> type) {
		try {
			return defaultMapper.get().readValue(json, type);
		} catch (Exception e) {
			throw new RuntimeException("Error when converting JSON to object.", e);
		}
	}

}
