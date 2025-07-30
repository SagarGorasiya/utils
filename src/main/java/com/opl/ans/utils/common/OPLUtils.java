package com.opl.ans.utils.common;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Blob;
import java.sql.Clob;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.ObjectUtils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.opl.ans.utils.enums.ConstitutionEnum;
import com.opl.ans.utils.enums.SwmsConstitution;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.ObjectUtils;

import com.opl.ans.utils.enums.ConstitutionEnum;
import com.opl.ans.utils.enums.SwmsConstitution;

public class OPLUtils {

    private static final Logger logger = LoggerFactory.getLogger(OPLUtils.class);

    public static final String REQUEST_HEADER_AUTHENTICATE = "req_auth";
    public static final String REQUEST_HEADER_AUTHENTICATE_VALUE = "true";
    public static final String PATTERN = "\\B(?=\\d(?=(?:\\d{2})+(?!\\d)))";
    public static final String REPLACE = ",";

    public static final Double DEFAULT_ZERO = 0.0d;
    private static final DecimalFormat DECIMAL_FORMAT = new DecimalFormat("0.00");

    public static Double formatDouble(double value) {
        try {
            return Double.parseDouble(DECIMAL_FORMAT.format(value));
        } catch (Exception e) {
            return null;
        }
    }

    public static boolean isListNullOrEmpty(Collection<?> data) {
        return (data == null || data.isEmpty());
    }

    public static String isStringEmpty(String value) {
        value = value.trim();
        if (value.isEmpty() || value == null || "undefined".equals(value) || "null".equals(value) || "".equals(value)) {
            return "";
        }
        return value;
    }

    public static boolean isObjectNullOrEmpty(Object value) {
        return (value == null || (value instanceof String s ? (s.isEmpty() || "".equals(s.trim()) || "null".equals(value) || "undefined".equals(value)) : false));
    }

    public static boolean isObjectNullOrEmptyOrDash(Object value) {
        return (value == null || (value instanceof String s ? (s.isEmpty() || "".equals(s.trim()) || "null".equals(value) || "-".equals(value) || "undefined".equals(value)) : false));
    }

    @SuppressWarnings("rawtypes")
    public static boolean isObjectListNull(Object... args) {
        for (Object object : args) {
            boolean flag = false;
            if (object instanceof List list) {
                flag = isListNullOrEmpty(list);
                if (flag)
                    return true;
                else
                    continue;
            }
            flag = isObjectNullOrEmpty(object);
            if (flag)
                return true;
        }
        return false;
    }

    public static Double getPMTCalculationByLoanAmt(double roi, double tenure, double circularLoanAmount) {
        return roi / (1.0D - Math.pow(1.0D + roi, -tenure)) * circularLoanAmount * 12.0D;
    }

    public static Double convertRoundOffValue(Double finalLoanAmountNew) {
        // logger.info("ENTER CONVERT RounfOFF Value======>"+finalLoanAmountNew);
        // THIS IS USE FOR BEFORE VALE DIGIT 3 IS BASED ON 500 CONDITION EX. 4714415.0
        // RES.4714000.0

        Double finalEligibleValue;
        Long firstDgt;
        if (finalLoanAmountNew != null) {
            String s1 = String.valueOf(finalLoanAmountNew);
            s1 = s1.substring(0, s1.indexOf('.'));
            Long val = 0l;
            Long l1 = 0l;
            String s2 = s1;

            val = Long.parseLong(s2);
            if (val > 3) {
                s2 = String.valueOf(val);
//		                    logger.info("ACTUAL VALUE------->"+s2);
                if (s2.length() > 3) {

                    l1 = Long.parseLong(s2.substring(s2.length() - 3));
                    if (l1 > 500) {
                        s2 = s2.substring(0, s2.length() - 3);
                        firstDgt = Long.parseLong(s2);
//		                    logger.info("IF VALUE IS MORE THEN--(500)----->>>>>" + firstDgt);
                        firstDgt++;
                    } else {
                        s2 = s2.substring(0, s2.length() - 3);
                        firstDgt = Long.parseLong(s2);
                        // firstDgt = Long.parseLong(s2);
//		                    logger.info("IF VALUE IS Less THEN---(500)---->>>>>" + firstDgt);
                    }

                    s1 = firstDgt.toString() + "000";
                    finalEligibleValue = Double.parseDouble(s1);
//		        logger.info("FINAL ACTUAL VALUE AFTER ROUNDOFF---->>>>>" + finalEligibleValue);
                    return finalEligibleValue;
                }
            }
        }
        return finalLoanAmountNew;
    }

    public static Double checkInfinityValueAndIsNAN(Double value) {
        if (value == null || Double.isNaN(value) || Double.isInfinite(value)) {
            return DEFAULT_ZERO;
        } else {
            return value;
        }
    }

    /**
     * Accepts double value like 14.55 and return 10 and if 15 than 20
     *
     * @param finalLoanAmountNew
     * @return
     */
    public static Double convertRoundOffValueToTen(Double finalLoanAmountNew) {
        finalLoanAmountNew = checkInfinityValueAndIsNAN(finalLoanAmountNew);
        Double finalEligibleValue;
        Long firstDgt;
        if (finalLoanAmountNew != null) {

            String s1 = String.valueOf(finalLoanAmountNew);
            s1 = s1.substring(0, s1.indexOf('.'));

            Long val = 0l;
            Long l1 = 0l;
            String s2 = s1;

            val = Long.parseLong(s2);
            if (val > 1) {
                s2 = String.valueOf(val);
                if (s2.length() > 1) {

                    l1 = Long.parseLong(s2.substring(s2.length() - 1));

                    if (l1 > 4) {
                        s2 = s2.substring(0, s2.length() - 1);
                        firstDgt = Long.parseLong(s2);
                        firstDgt++;
                    } else {
                        s2 = s2.substring(0, s2.length() - 1);
                        firstDgt = Long.parseLong(s2);
                    }

                    s1 = firstDgt.toString() + "0";
                    finalEligibleValue = Double.parseDouble(s1);
                    return finalEligibleValue;
                }
            }
        }
        return finalLoanAmountNew;
    }

    public static boolean isNumeric(String strNum) {
        if (isObjectNullOrEmpty(strNum)) {
            return false;
        }

        try {
            if (strNum == null || Double.isNaN(Double.valueOf(strNum)) || Double.isInfinite(Double.valueOf(strNum))) {
                return false;
            }
            Double.parseDouble(strNum);
        } catch (NumberFormatException nfe) {
            return false;
        }
        return true;
    }

    public static String generateUUID() {
        return UUID.randomUUID().toString();
    }

    public static List<String> getConstitutionByPan(String panNo) {
        logger.info("getConstitutionByPan :-- " + panNo);
        if (!isObjectNullOrEmpty(panNo) && panNo.length() == 10) {
            String charAt = Character.toString(panNo.charAt(3));

            switch (charAt.toUpperCase()) {
                case "A": {
                    return Arrays.asList(ConstitutionEnum.ASSOCIATION_OF_PERSONS.getValue());
                }
                case "B": {
                    return Arrays.asList(ConstitutionEnum.BODY_OF_INDIVIDUALS.getValue());
                }

                case "C": {
                    return Arrays.asList(ConstitutionEnum.PRIVATE_LIMITED.getValue(), ConstitutionEnum.PUBLIC_LTD_UNLISTED.getValue(), ConstitutionEnum.ONE_PERSON_COMPANY.getValue());
                }
                case "E": {
                    return Arrays.asList(ConstitutionEnum.LIMITED_LIABILITY_PARTNERSHIP.getValue());
                }

                case "F": {
                    return Arrays.asList(ConstitutionEnum.PARTNERSHIP.getValue(), ConstitutionEnum.LIMITED_LIABILITY_PARTNERSHIP_LLP.getValue());
                }

                case "G": {
                    return Arrays.asList(ConstitutionEnum.GOVERNMENT_ENTITY.getValue(), ConstitutionEnum.OTHERS.getValue());
                }

                case "H": {
                    return Arrays.asList(ConstitutionEnum.HUF.getValue());
                }

                case "P": {
                    return Arrays.asList(ConstitutionEnum.SOLE_PROPRIETORSHIP.getValue());
                }

                case "T": {
                    return Arrays.asList(ConstitutionEnum.TRUST.getValue());
                }
                default: {
                    logger.warn("pan number did not match,  PAN:-- " + panNo);
                    return Collections.emptyList();
                }

            }
        }
        logger.warn("pan number is not valid  PAN:-- " + panNo);

        return Collections.emptyList();
    }

    public static Integer findIndiNonIndiByPan(String panNo) {
        logger.info("getConstitutionByPan :-- " + panNo);
        if (!isObjectNullOrEmpty(panNo) && panNo.length() == 10) {
            String charAt = Character.toString(panNo.charAt(3));
            switch (charAt.toUpperCase()) {

                case "P": {
                    return SwmsConstitution.INDIVIDUAL.getId();
                }

                default: {
                    return SwmsConstitution.NONINDIVIDUAL.getId();
                }

            }
        }
        logger.warn("pan number is not valid  PAN:-- " + panNo);
        return null;
    }

    public static String generateUUIDOfLength20() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 20);
    }

    public static String removeSplChar(String value) {
        return value.replaceAll("\n", "").replaceAll("\r", "")
                .replaceAll("\t", "").replaceAll("\"", " ");
    }

    //	 public static String generateCurrency(String amount) {
//	        String newAmount = "";
//	        if(!OPLUtils.isObjectNullOrEmpty(amount) && !amount.contains(REPLACE)){
//	            amount = amount.replaceAll("\\..*$","");
//	            newAmount = amount.replaceAll(PATTERN, REPLACE);
//	        } else {
//	            newAmount = amount;
//	        }
//	        return newAmount;
//	    }
    public static String generateCurrency(String amount) {
        if (!OPLUtils.isObjectNullOrEmpty(amount)) {
            Double value = Double.valueOf(amount);
            if (value < 1000) {
                return formatToIndianCurrency("###", value);
            } else {
                double hundreds = value % 1000;
                int other = (int) (value / 1000);
                return formatToIndianCurrency(",##", other) + ',' + formatToIndianCurrency("000", hundreds);
            }
        }
        return amount;
    }

    private static String formatToIndianCurrency(String pattern, Object value) {
        return new DecimalFormat(pattern).format(value);
    }

    public static void getJsonFileFromObject(String Path, Object data) {


//		 Path path = Paths.get("SandipData.txt");
        Path path = Paths.get(Path);
        try {
            String stringfromObject = MultipleJSONObjectHelper.getStringfromObject(data);
            String contents = MultipleJSONObjectHelper.getStringfromObject(stringfromObject);
            Files.write(path, contents.getBytes());
        } catch (IOException e) {
            // TODO Auto-generated catch block

        }
    }

    public static StringBuilder validateRequest(Object request) {
        StringBuilder errors = new StringBuilder();
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();
        Set<ConstraintViolation<Object>> violations = validator.validate(request);
        if (!OPLUtils.isListNullOrEmpty(violations)) {
            ConstraintViolation<Object> validate = violations.stream().findFirst().get();
            if (!OPLUtils.isObjectNullOrEmpty(validate)) {
//					String fieldName = validate.getPropertyPath().toString();
//					errors.append(fieldName + ":" + validate.getMessage().toString() + " ");
                errors.append(validate.getMessage().toString() + " ");
                return errors;
            }
        }
        return null;
    }

    /**
     * Custom roundOff logic for scheme In-Principle amount round-off
     */
    public static Double roundOffInpAmt(Double amount) {
        amount = checkInfinityValueAndIsNAN(amount);
        Double roundedVal = amount;
        if (amount > 99 && amount <= 10000) {
            roundedVal = roundOffNumberUpperLower(amount, 100, false);
        } else if (amount > 10000 && amount <= 100000) {
            roundedVal = roundOffNumberUpperLower(amount, 500, false);
        } else if (amount > 100000) {
            roundedVal = roundOffNumberUpperLower(amount, 1000, false);
        }
        return roundedVal;
    }

	public static Double roundOffInpAmtWithOneHundred(Double amount) {
		amount = checkInfinityValueAndIsNAN(amount);
		return roundOffNumberUpperLower(amount, 100, false);
	}

    public static Double roundOffNumberUpperLower(Double number, Integer multiple, Boolean isFloor) {
        Double result = multiple.doubleValue();
        if (number % multiple == 0) {
            return number;
        }

        // If not already multiple of given number
        if (number % multiple != 0) {

            Integer division = (int) (number / multiple);

            if (Boolean.TRUE.equals(isFloor)) {
                division = division + 1;
            }
            result = division.doubleValue() * multiple;
        }
        return result;
    }

    // remove new line and unicode from string
    public static String makeCleanString(String value) {
        return value.replace("\n", "").replace("\r", "").replaceAll("[\\p{Cf}]", "");
    }

    //split string 
    public static String[] splitStringByComma(String value) {
        if (value == null || value.trim().isEmpty()) {
            return new String[0];
        }
        return value.trim().split("\\s*,\\s*"); 
    }
    
    public static String getOrdinalNumber(Integer value) {

        if (OPLUtils.isObjectNullOrEmpty(value)) {
            return "";
        }

        if (value >= 11 && value <= 13) {
            return value + "th";
        }

        int tenRemainder = value % 10;

        switch (tenRemainder) {
            case 1:
                return value + "st";
            case 2:
                return value + "nd";
            case 3:
                return value + "rd";
            default:
                return value + "th";
        }
    }

    public static String numberToWord(Object number) {
        Long longNumber = 0l;
        try {
            if (OPLUtils.isObjectNullOrEmpty(number)) {
                return null;
            }
            if (number instanceof Long long1)

                longNumber = long1;
            else if (number instanceof Integer integer) {
                longNumber = integer.longValue();
            } else if (number instanceof Double) {
                longNumber = Double.valueOf(number.toString()).longValue();
            } else if (number instanceof String string) {
                longNumber = Long.valueOf(string);
            }
            return NumbersUtils.convertIntoWord(longNumber);
        } catch (Exception e) {
            return null;
        }
    }

    public static Double roundOffWithPlaces(Double value, Integer places) {
        if (places < 0) throw new IllegalArgumentException();
        long factor = (long) Math.pow(10, places);
        value = value * factor;
        long tmp = Math.round(value);
        return (double) tmp / factor;
    }

    public static Boolean isStringContainsSpecialCharacters(String inputString) {
        return isStringContainsSpecialCharacters(inputString, "[A-Za-z0-9 @&,.:;_']+$");
    }

    public static Boolean isStringContainsSpecialCharacters(String inputString, String pattern) {
        try {
            if (isObjectNullOrEmpty(inputString)) {
                return false;
            } else {
                return !inputString.matches(pattern);
            }
        } catch (Exception e) {
            return false;
        }
    }

    @SuppressWarnings("unused")
    public static String readClob(Clob clob) {
        try {
            if (clob != null)
                return clob.getSubString(1, (int) clob.length());
        } catch (Exception e) {
            logger.error("Error while read clob data :: [{}]", e.getMessage());
        }
        return null;
    }

    public static String getSchemeData(String name, boolean isShortName, String defaultValue) {
        String schemeData = getSchemeData(name, isShortName);
        if (schemeData == null)
            schemeData = defaultValue;
        return schemeData;
    }
	
	public static String getSchemeData(String name, boolean isShortName) {
		Object schemeName;
		if (isShortName) {
			schemeName = System.getenv("BS_" + name + "_SCHEME_SHORT_NAME");
		} else {
			schemeName = System.getenv("BS_" + name + "_SCHEME_NAME");
		}
		if (!OPLUtils.isObjectNullOrEmpty(schemeName)) {
			return schemeName.toString();
		}
		return null;
	}

	public static boolean isNullOrEmpty(Object obj){
		if(obj == null)
			return true;
		if(obj instanceof String)
			return isEmpty((String) obj);
		return ObjectUtils.isEmpty(obj);
	}
	
	public static boolean isEmpty(String str){
		if(str == null)
			return true;
		
		str = str.trim();
		return str.isEmpty() || str.equalsIgnoreCase("null") || str.equals("{}") || str.equals("[]") || str.equalsIgnoreCase("undefined");
	}
	
	public static class JsonConvert {
		public static <T> T convertJSONToObjectResponse(String response, Class<T> classType) {
			ObjectMapper mapper = new ObjectMapper();
			try {
				return mapper.readValue(response, classType);
			} catch (Exception e) {
				logger.error("Exception {} ", e);
				return null;
			}
		}
	}
	
	public enum MediaType {
		ALL("ALL", "*/*"), APPLICATION_ATOM_XML("APPLICATION_ATOM_XML", "application/atom+xml"), APPLICATION_FORM_URLENCODED("APPLICATION_FORM_URLENCODED", "application/x-www-form-urlencoded"),
		APPLICATION_JSON("APPLICATION_JSON", "application/json"), APPLICATION_JSON_UTF8("APPLICATION_JSON_UTF8", "application/json;charset=UTF-8"),
		APPLICATION_OCTET_STREAM("APPLICATION_OCTET_STREAM", "application/octet-stream"), APPLICATION_PDF("APPLICATION_PDF", "application/pdf"),
		APPLICATION_RSS_XML("APPLICATION_RSS_XML", "application/rss+xml"), APPLICATION_XHTML_XML("APPLICATION_XHTML_XML", "application/xhtml+xml"),
		APPLICATION_XML("APPLICATION_XML", "application/xml"), MULTIPART_FORM_DATA("MULTIPART_FORM_DATA", "multipart/form-data"), TEXT_HTML("TEXT_HTML", "text/html"),
		TEXT_PLAIN("TEXT_PLAIN", "text/plain"), TEXT_XML("APPLICATION_JSON", "text/xml"), IMAGE_GIF("IMAGE_GIF", "image/gif"), IMAGE_JPEG("IMAGE_JPEG", "image/jpeg"),
		IMAGE_PNG("IMAGE_PNG", "image/png");

		private final String mediaType;
		private final String value;

		MediaType(String mediaType, String value) {
			this.mediaType = mediaType;
			this.value = value;
		}

		public String getMediaType() {
			return mediaType;
		}

		public String getValue() {
			return value;
		}
	}
	
	private static List<String> messageList;

	public static List<String> getMessageList() {
		return messageList;
	}

	public static void setMessageListEmpty() {
		OPLUtils.messageList = new ArrayList<>();
	}
	
	public static String convertTOCommaSpe(String[] name){
		try {
			if(name!=null) {
				if (name.length > 0) {
				    StringBuilder nameBuilder = new StringBuilder();
		
				    for (String n : name) {
				        nameBuilder.append("").append(n.replace("'", "\\'")).append(",");
				        // can also do the following
				        // nameBuilder.append("'").append(n.replace("'", "''")).append("',");
				    }
		
				    nameBuilder.deleteCharAt(nameBuilder.length() - 1);
		
				    return nameBuilder.toString();
				} else {
				    return null;
				}
			}else {
				return null;
			}
		}catch (Exception e) {
			return null;
		}
		
	}
	
	public static boolean isObjectNullOrEmptyOrZero(Object value) {
		return (value == null || (value instanceof String
				? (((String) value).isEmpty() || "".equals(((String) value).trim()) || "null".equals(value)
						|| "undefined".equals(value) || "0".equals(value) || "0.0".equals(value)) : value.equals(0d) || (value.equals(0.0d) || (value.equals(0.0) || (value.equals(0))))));
	}
	
	

    public static boolean isObjectNullOrEmptyForAllFilds(Object object) {
        if (object == null) {
            return true;
        }
        if (object instanceof String) {
            return ((String) object).isEmpty();
        }
        if (object instanceof List) {
            return ((List<?>) object).isEmpty();
        }
        return false;
    }

    // Generic method to check any domain class object for null or empty fields
    public static boolean isObjectFieldsNullOrEmpty(Object object, Object... ignoreFields) {
        if (object == null) {
            return true;
        }

        Class<?> objectClass = object.getClass();
        Field[] fields = objectClass.getDeclaredFields();

        for (Field field : fields) {
            field.setAccessible(true); 
            try {
                if (Arrays.asList(ignoreFields).contains(field.getName())) {
                    continue;
                }
                Object value = field.get(object);
                if (isObjectNullOrEmptyForAllFilds(value)) {
                    return true;
                }

            } catch (IllegalAccessException e) {
            	logger.error("Error while call isObjectFieldsNullOrEmpty ::",e);
            }
        }

        return false;
    }
    
    
    public static String clobOrBlobToString(Object data) {
		   if(data instanceof String) {
			   return String.valueOf(data);
		   }else if(data instanceof Clob) {
			   return clobToString((Clob)data);
		   }else if(data instanceof Blob) {
			   return convertBlobToString((Blob)data);
		   }
		   return null;
	   }
  
		public static String clobToString(Clob data) {
			if (!OPLUtils.isObjectNullOrEmpty(data)) {
				StringBuilder sb = new StringBuilder();
				try {
					Reader reader = data.getCharacterStream();
					BufferedReader br = new BufferedReader(reader);
					String line;
					while (null != (line = br.readLine())) {
						sb.append(line);
					}
					br.close();
				} catch (Exception e) {
					logger.info("Exception while casting clobToString {} ",e);
				}
				return sb.toString();
			}
			return null;
		}
		
		public static String convertBlobToString(Blob blob) {
			try {
				byte[] bdata = blob.getBytes(1, (int) blob.length());
				String text = new String(bdata);
				return text;
			} catch (Exception e) {
				logger.info("Exception while casting convertBlobToString {}",e);
				
			}
			return null;
		}
}
