package com.opl.ans.utils.common;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang.StringEscapeUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.ibm.icu.text.NumberFormat;

public class CAMUtils {
	
	private static final Logger logger = LoggerFactory.getLogger(CAMUtils.class);

	static DecimalFormat decimal = new DecimalFormat("#,##0.00");

	public static final String NAME_MATCH_BUREAU = "Bureau";
	public static final String NO_SHARING_DATA = "OFF";

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static Object printFields(Object obj, Map<String, Object> data) throws Exception {
		if (obj != null) {
			if (obj.getClass().isArray()) {
				// Do nothing because of X and Y.
			}
		} else {
			return obj;
		}
		if (obj instanceof List lst) {
			for (Object o : lst) {
				o = printFields(o, data);
			}
		} else if (obj instanceof Map map) {
			Set keySet = map.keySet();
			for (Object key : keySet) {
				map.put(key,printFields(map.get(key), data));
			}
		} else if (obj instanceof String string) {
			obj = StringEscapeUtils.escapeXml(string.replaceAll("--", ""));
			return obj;
		} else if (obj instanceof Double double1) {
			if (!Double.isNaN(double1)) {
				return convertToDoubleForXml(obj, null);
			}
		} else {
			if (obj.getClass().getName().startsWith("com.opl")) {
				Field[] fields = obj.getClass().getDeclaredFields();
				for (Field field : fields) {
					if ((field.getModifiers() & Modifier.STATIC) == Modifier.STATIC) {
						// Do nothing because of X and Y.
					} else {
						field.setAccessible(true);
						Object value = field.get(obj);
						field.set(obj, printFields(value, data));
					}
				}
			}
		}
		return obj;
	}

	public static Object convertToDoubleForXml(Object obj, Map<String, Object> data) throws Exception {
		try {
			if (obj == null) {
				return null;
			}
			DecimalFormat decim = new DecimalFormat("0.00");
			if (obj instanceof Double) {
				obj = Double.parseDouble(decim.format(obj));
				return obj;
			} else if (obj.getClass().getName().startsWith("com.opl")) {
				Field[] fields = obj.getClass().getDeclaredFields();
				for (Field field : fields) {
					field.setAccessible(true);
					Object value = field.get(obj);
					if (data != null) {
						data.put(field.getName(), value);
					}
					if (!OPLUtils.isObjectNullOrEmpty(value) && value instanceof Double double1
							&& !Double.isNaN(double1)) {
						value = Double.parseDouble(decim.format(value));
						if (data != null) {
							value = decimal.format(value);
							data.put(field.getName(), value);
						} else {
							field.set(obj, value);
						}
					}
				}
			}
			if (data != null) {
				return data;
			}
			return obj;
		} catch (Exception e) {
			throw new Exception(e);
		}

	}

	public static Double addNumbers(Double... a) {
		Double sum = 0.0;
		if (!OPLUtils.isObjectNullOrEmpty(a)) {
			for (Double b : a) {
				if (!OPLUtils.isObjectNullOrEmpty(b))
					sum += b;
			}
		}
		return sum;
	}

	public static Double divideNumbers(Double a1, Double a2) {
		return !OPLUtils.isObjectListNull(a1, a2) && a1 != 0 && a2 != 0 ? (a1 / a2) : 0.0;
	}

	public static String convertValue(Double value) {
		NumberFormat formatter = NumberFormat.getNumberInstance(new Locale("en", "IN"));
		formatter.setMinimumFractionDigits(2);
		formatter.setMaximumFractionDigits(2);
		return !OPLUtils.isObjectNullOrEmpty(value) ? formatter.format(value) : "0";
	}

	public static Double substractNumbers(Double a, Double b) {
		a = OPLUtils.isObjectNullOrEmpty(a) ? 0.0 : a;
		b = OPLUtils.isObjectNullOrEmpty(b) ? 0.0 : b;
		return a - b;
	}

	public static Double multiplyNumbers(Double a1, Double a2) {
		return !OPLUtils.isObjectListNull(a1, a2) ? (a1 * a2) : 0.0;
	}

	public static Double substractThreeNumbers(Double a, Double b, Double c) {
		a = OPLUtils.isObjectNullOrEmpty(a) ? 0.0 : a;
		b = OPLUtils.isObjectNullOrEmpty(b) ? 0.0 : b;
		c = OPLUtils.isObjectNullOrEmpty(c) ? 0.0 : c;
		return a - b - c;
	}

	public static Object convertValueIndianCurrency(Object value) {
		if (value != null) {
			NumberFormat formatter = NumberFormat.getNumberInstance(new Locale("en", "IN"));
			formatter.setMinimumFractionDigits(0);
			formatter.setMaximumFractionDigits(0);
			return formatter.format(value);
		} else {
			return 0;
		}
	}

	public static Double convertStringCurrencyToDouble(String value) {
		if (value != null) {
			NumberFormat formatter = NumberFormat.getNumberInstance(new Locale("en", "IN"));
			try {
				Number num = formatter.parse(value);
				return num.doubleValue();
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				logger.info("Exception while convertStringCurrencyToDouble" + e);
			}
		}
		return 0d;
	}
	
	public static Object convertStringFormate(Object value) {
		try {
			return String.valueOf(convertValueIndianCurrency(decimal.parse(String.valueOf(value))));
		} catch (ParseException e) {
			logger.error("Exception while convertStringFormate", e);
		}
		return "0";
	}
	
	public static String getMonthValue(String mname){
    	if(!OPLUtils.isObjectNullOrEmpty(mname)){
			try{
				String fchar = mname.substring(0, 1).toUpperCase();
		    	String rchars =  mname.substring(1).toLowerCase();
		    	return fchar+""+rchars;
			}catch(Exception e){
				logger.info("Exception while getting month" + e);
			}
		}
		return "";
	}

}
