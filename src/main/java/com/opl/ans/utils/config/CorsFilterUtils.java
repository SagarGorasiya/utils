package com.opl.ans.utils.config;

import java.util.*;
import java.util.Map.Entry;

import com.opl.ans.utils.common.OPLUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class CorsFilterUtils {

    public static final Map<String, String> FILTER_MAP = new HashMap<>();
    private static final List<String> METHODS = Arrays.asList("OPTIONS", "TRACE");
    private static final List<String> METHODS1 = Arrays.asList("GET", "POST");

    static {
        FILTER_MAP.put("Access-Control-Allow-Origin", UrlsAns.getAnsWebDomainURL().replaceAll("https://", "")); // new
        FILTER_MAP.put("Access-Control-Allow-Methods", "GET,POST"); // new
        FILTER_MAP.put("Access-Control-Max-Age", "3600");
        FILTER_MAP.put("Access-Control-Allow-Headers", "Content-Type, Access-Control-Allow-Headers, X-Requested-With,auth_token,tk_ac,tk_rc,ur_cu,tk_lg,ck_obj,req_auth,is_decrypt,rrn");
        FILTER_MAP.put("X-Frame-Options", "SAMEORIGIN");
        FILTER_MAP.put("x-xss-protection", "1;mode=block");
        //Changes for PSB VAPT Changes
        //FILTER_MAP.put("Content-Security-Policy", "frame-ancestors script-src 'self'");
        FILTER_MAP.put("Content-Security-Policy",
                "default-src 'self'; " +
                        "script-src 'self' https://cdnjs.cloudflare.com https://unpkg.com; " +
                        "style-src 'self' https://fonts.googleapis.com; " +
                        "font-src https://fonts.gstatic.com; " +
                        "frame-ancestors 'none'; " +
                        "object-src 'none'; " +
                        "base-uri 'self';");
        FILTER_MAP.put("Strict-Transport-Security", "max-age=63072000; includeSubDomains; preload");
        FILTER_MAP.put("X-Content-Type-Options", "no sniff");
        FILTER_MAP.put("Cache-control", "no-store, no-cache");
        //addde for ib vapt patches
        FILTER_MAP.put("Referrer-Policy", "no-referrer");
        FILTER_MAP.put("Permissions-Policy", "geolocation 'none'; camera 'none'; speaker 'none'; always;");
        FILTER_MAP.put("X-Permitted-Cross-Domain-Policies", "master-only");
        FILTER_MAP.put("Pragma", "no-cache");


    }

    public static boolean setHeader(HttpServletResponse response, HttpServletRequest request) {
        Set<Entry<String, String>> entrySet = CorsFilterUtils.FILTER_MAP.entrySet();
        for (Entry<String, String> entery : entrySet) {
            response.setHeader(entery.getKey(), entery.getValue());
        }
        if (METHODS.contains(request.getMethod())) {
            String origin = request.getHeader("origin");
            if (!OPLUtils.isObjectNullOrEmpty(origin) && (origin.contains("http://localhost:") || origin.contains("https://localhost:"))) {
                response.setStatus(HttpServletResponse.SC_OK);
            } else {
                response.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
            }
            return Boolean.TRUE;
        } else {
            if (METHODS1.contains(request.getMethod())) {
                return Boolean.FALSE;
            } else {
                response.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
                return Boolean.TRUE;
            }
        }

    }

}
