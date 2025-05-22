package com.opl.ans.utils.common;

import java.lang.reflect.Field;
import java.util.Arrays;

public class PatternUtils {

    private static final String ALPHA_NUMERIC_SPECIAL_CHARACTERS_ALLOW = "[^\\x20-\\x7E]";

    /**
     * @param object = Actual object to be checked
     * @throws Exception = In case all characters are removed from specific key and value is null then exception throws
     */
    public static void removeCharactersFromObj(Object object) throws Exception {
        removeCharactersFromObj(object, null);
    }

    /**
     * @param object           = Actual object to be checked
     * @param ignoreProperties = Ignoring specific key to apply pattern validation
     * @throws Exception = In case all characters are removed from specific key and value is null then exception throws
     */
    public static void removeCharactersFromObj(Object object, String[] ignoreProperties) throws Exception {
        removeCharactersFromObj(object, true, ignoreProperties);
    }

    /**
     * @param object           = Actual object to be checked
     * @param isCallDefault    = Default pattern to be checked
     * @param ignoreProperties = Ignoring specific key to apply pattern validation
     * @param patterns         = To provide custom patterns
     * @throws Exception = In case all characters are removed from specific key and value is null then exception throws
     */
    public static void removeCharactersFromObj(Object object, boolean isCallDefault, String[] ignoreProperties, String... patterns) throws Exception {
        for (Field field : object.getClass().getDeclaredFields()) {
            if (!OPLUtils.isObjectNullOrEmpty(ignoreProperties) && Arrays.stream(ignoreProperties).anyMatch(a -> a.equalsIgnoreCase(field.getName()))) // Ignoring ignoreProperties parameters
                continue;
            field.setAccessible(true);  // To access private fields
            Object value = field.get(object);  // Get the value of the field
            if (!OPLUtils.isObjectNullOrEmpty(value) && value instanceof String fieldValue) {  // Check if the field is a string
                if (isCallDefault) {
                    fieldValue = fieldValue.replaceAll(ALPHA_NUMERIC_SPECIAL_CHARACTERS_ALLOW, "");
                }
                if (patterns != null) {
                    for (String pattern : patterns) {
                        fieldValue = fieldValue.replaceAll(pattern, "");
                    }
                }
                fieldValue = fieldValue.replaceAll("\\s+", " ").trim();
                if (OPLUtils.isObjectNullOrEmpty(fieldValue)) {
                    throw new Exception("Data is null or empty after replace. Original data is " + value);
                }
                field.set(object, fieldValue);
            }
        }
    }

    /**
     * @param data    = Actual value to be checked
     * @param pattern = Find particular string/character(s)/regex to get replaced
     * @return = Returning updated string
     */
    public static String replaceCharacters(String data, String pattern) {
        return replaceCharacters(data, pattern, "");
    }

    /**
     * @param data        = Actual value to be checked
     * @param pattern     = Find particular string/character(s)/regex to get replaced
     * @param replaceWith = Replace string/character(s) matched with 'pattern'
     * @return = Returning updated string
     */
    public static String replaceCharacters(String data, String pattern, String replaceWith) {
        if (pattern == null) {
            pattern = ALPHA_NUMERIC_SPECIAL_CHARACTERS_ALLOW;
        }
        data = data.replaceAll(pattern, replaceWith);
        data = data.replaceAll("\\s+", " ").trim();
        return data;
    }

}
