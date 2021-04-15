package com.opl.ans.utils.common;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;

/**
 * Created by dhaval.panchal on 15-Oct-19.
 */
public class UserCreationUtil {

    public static final String COULD_NOT_LIST = "Couldn't list";
    public static final String SUCCESSFULLY_LISTED = "Successfully Listed";

    public static final Integer MSME = 1;
    public static final Integer PERSONAL_LOAN = 3;
    public static final Integer HOME_LOAN = 5;
    public static final Integer EDUCATION_LOAN = 9;
    public static final Integer AUTO_LOAN = 8;
    public static final Integer MUDRA_LOAN = 10;
    public static final Integer EDFS_LOAN = 21;
    public static final Integer EVFS_LOAN = 22;

    public static final Long BRANCH_EXCEL_LIST_FOR_MSME = 631l;
    public static final Long USER_EXCEL_LIST_FOR_MSME = 632l;
    public static final Long TIER_EXCEL_LIST_FOR_MSME = 633l;

    public static final Long BRANCH_EXCEL_LIST_FOR_ML = 634l;
    public static final Long USER_EXCEL_LIST_FOR_ML = 635l;
    public static final Long TIER_EXCEL_LIST_FOR_ML = 636l;

    public static final Long BRANCH_EXCEL_LIST_FOR_PL = 637l;
    public static final Long USER_EXCEL_LIST_FOR_PL = 638l;
    public static final Long TIER_EXCEL_LIST_FOR_PL = 639l;


    public static final Long BRANCH_EXCEL_LIST_FOR_AL = 643l;
    public static final Long USER_EXCEL_LIST_FOR_AL = 644l;
    public static final Long TIER_EXCEL_LIST_FOR_AL = 645l;

    public static final Long BRANCH_EXCEL_LIST_FOR_EL = 680L;
    public static final Long USER_EXCEL_LIST_FOR_EL = 681L;
    public static final Long TIER_EXCEL_LIST_FOR_EL = 682L;

    public static final Long BRANCH_EXCEL_LIST_FOR_HL = 683l;
    public static final Long USER_EXCEL_LIST_FOR_HL = 684l;
    public static final Long TIER_EXCEL_LIST_FOR_HL = 685l;
    
    public static final Long BRANCH_EXCEL_LIST_FOR_BL = 691l; // Loans for bussiness activity
    public static final Long USER_EXCEL_LIST_FOR_BL = 692l;
    public static final Long TIER_EXCEL_LIST_FOR_BL = 693l;

    public static final List<String> URLS_BRFORE_LOGIN  = new ArrayList<String>(8);

    public static final String INVALID_REQUEST = "Invalid Request";
    public static final String INVALID_REQUEST_MSG = "Invalid Request {}";
    public static final String COULD_NOT_PARSE_JSON_MSG = "Could Not Parse Json {}";
    public static final String DOCUMENT_PARSE_ERROR_IN_SERVER_SIDE_VALIDATION = "Document Parse Error in Server Side Validation {}";
    public static final String EXCEPTION = "Exception : ";

    static {
        URLS_BRFORE_LOGIN.add("/user/error".toLowerCase());
        URLS_BRFORE_LOGIN.add("/user/updateBsUser".toLowerCase());
    }

    private static List<String> urlsBrforeLogin = null;

    public static List<String> getUrlsBrforeLogin() {
        return urlsBrforeLogin;
    }

    public static String convertRoleName(String roleName){
        switch (roleName){
            case "Branch_Maker":
                return "8";
            case "Branch_Checker/Approver":
                return "9";
            case "Branch_Checker":
                return "9";
            case "Branch_Approver":
                return "9";
            case "Admin_Checker":
                return "11";
            case "Admin_Maker":
                return "10";
            case "Head_Office":
                return "5";
            default:
                return null;
        }
    }

    public static boolean isListNullOrEmpty(Collection<?> data) {
        return (data == null || data.isEmpty());
    }

    public static boolean isObjectNullOrEmpty(Object value) {
        return (value == null
                || (value instanceof String
                ? (((String) value).isEmpty() || "".equals(((String) value).trim()) || "null".equals(value)
                || "undefined".equals(value))
                : false));
    }

    public static boolean isObjectListNull(Object... args) {
        for (Object object : args) {
            boolean flag = false;
            if (object instanceof List) {
                flag = isListNullOrEmpty((List) object);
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

    public static Boolean convertBoolean(Object obj){
        try {
            if(!isObjectNullOrEmpty(obj)) {
                return (Boolean) obj;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static Long convertLong(Object obj){
        try {
            if(!isObjectNullOrEmpty(obj)) {
                BigInteger value =  (BigInteger) obj;
                return value.longValue();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static String convertString(Object obj){
        try {
            if(!isObjectNullOrEmpty(obj)) {
                if(obj instanceof String) {
                    String value = (String) obj;
                    return value;
                } else {
                    return String.valueOf(obj);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static Integer convertInteger(Object obj){
        try {
            if(!isObjectNullOrEmpty(obj)) {
                if(obj instanceof Number) {
                    BigInteger value = (BigInteger) obj;
                    return value.intValue();
                } else {
                    return (Integer) obj;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static Date convertDate(Object obj){
        try {
            if(!isObjectNullOrEmpty(obj)) {
                return (Date) obj;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static Double convertDouble(Object obj){
        try {
            if(!isObjectNullOrEmpty(obj)) {
                if(obj instanceof BigDecimal) {
                    BigDecimal value = (BigDecimal) obj;
                    return value.doubleValue();
                } else {
                    return (Double) obj;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    static {
        urlsBrforeLogin = new ArrayList<>();
        urlsBrforeLogin.add("/user/login");
        urlsBrforeLogin.add("/user/loginForApp");
        urlsBrforeLogin.add("/user/accessToken");
        urlsBrforeLogin.add("/user/logoutUser");
        urlsBrforeLogin.add("/user/findByUserName");
        urlsBrforeLogin.add("/user/register");
        urlsBrforeLogin.add("/user/otp");
        urlsBrforeLogin.add("/user/email");
        urlsBrforeLogin.add("/user/captcha/gen");
        urlsBrforeLogin.add("/user/otp/resend");
        urlsBrforeLogin.add("/user/email/forgotpassword");
        urlsBrforeLogin.add("/user/getTokens");
        urlsBrforeLogin.add("/user/getTokensForClient");
        urlsBrforeLogin.add("/user/domain/login");
        urlsBrforeLogin.add("/user/get/email");
        urlsBrforeLogin.add("/user/generateOtp");
        urlsBrforeLogin.add("/user/email/verification");
        urlsBrforeLogin.add("/user/set/password");
        urlsBrforeLogin.add("/user/send/login/otp");
        urlsBrforeLogin.add("/user/login/email");
        urlsBrforeLogin.add("/user/campaign/getAllCampaign");
        urlsBrforeLogin.add("/user/otp/checkOtpVarification");
        urlsBrforeLogin.add("/user/email/linkVerification");
        urlsBrforeLogin.add("/user/updateForceFullyPassword");
        urlsBrforeLogin.add("/user/otp/sendOTPonMobileAndEmail");
        urlsBrforeLogin.add("/user/updatePasswordForDealerCustomer");
        urlsBrforeLogin.add("/user/isPasswordChangedForDealerUser");
        urlsBrforeLogin.add("/user/otp/validateOTP");
        urlsBrforeLogin.add("/user/gstLinkVerification");
        urlsBrforeLogin.add("/user/reportUserLinkVerification");
        urlsBrforeLogin.add("/user/validate_cbl");
        urlsBrforeLogin.add("/user/call_eclgs_cbl");
        urlsBrforeLogin.add("/user/get_eclgs_stage");
        urlsBrforeLogin.add("/user/save-data-oneform");
        urlsBrforeLogin.add("/user/validate-scrub-cbl");
		/* urlsBrforeLogin.add("/user/getFlowType"); */

//        urlsBrforeLogin.add("/user/mobile" + VersionConstant.MobileController.VERSION_V1_0 + "/login");
//        urlsBrforeLogin.add("/user/mobile" + VersionConstant.MobileController.VERSION_V1_0 + "/accessToken");
//        urlsBrforeLogin.add("/user/mobile" + VersionConstant.MobileController.VERSION_V1_0 + "/logoutUser");
//        urlsBrforeLogin.add("/user/mobile" + VersionConstant.MobileController.VERSION_V1_0 + "/send/login/otp");
//
//        urlsBrforeLogin.add("/user/mobile" + VersionConstant.MobileController.VERSION_V2_0 + "/login");
//        urlsBrforeLogin.add("/user/mobile" + VersionConstant.MobileController.VERSION_V2_0 + "/accessToken");
//        urlsBrforeLogin.add("/user/mobile" + VersionConstant.MobileController.VERSION_V2_0 + "/logoutUser");
//        urlsBrforeLogin.add("/user/mobile" + VersionConstant.MobileController.VERSION_V2_0 + "/send/login/otp");

        urlsBrforeLogin.add("/user/v2/saveStadaloneApplicationAuditLog");
        urlsBrforeLogin.add("/user/v2/saveStadaloneApplicationAuditLogForLink");
        urlsBrforeLogin.add("/user/update/optoutStatusByFsUserId");
        urlsBrforeLogin.add("/user/saveIndustryPopUpData");
        urlsBrforeLogin.add("/user/updatePasswordForDfsDealerCustomer");
        urlsBrforeLogin.add("/user/isPasswordChangedForDfsDealerUser");
        urlsBrforeLogin.add("/user/updatePasswordForVfsVendorCustomer");
        urlsBrforeLogin.add("/user/isPasswordChangedForVfsVendorUser");

    }

}
