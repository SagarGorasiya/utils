package com.opl.ans.utils.config;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ResourceBundle;

public class UrlsAns {

	private static final ResourceBundle bundle = ResourceBundle.getBundle("urls");

	public static String getLocalIpAddress(UrlType urlType) {
		try {
			String serverIp = InetAddress.getLocalHost().getHostAddress().trim();
			StringBuilder strUrl = new StringBuilder().append(bundle.getString(UrlType.HTTP.getPortUrl()))
					.append(serverIp);

			return strUrl.append(bundle.getString(urlType.getPortUrl())).toString();

		} catch (UnknownHostException e) {
			e.printStackTrace();
		}
		return null;
	}

	public static String getDomainSpecificUrl(DomainUrlType urlType) {
		try {
			StringBuilder strUrl = new StringBuilder().append(bundle.getString(DomainUrlType.DOMAIN_NAME.getPortUrl()));

			return strUrl.append(bundle.getString(urlType.getPortUrl())).toString();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public static String getDomainUrl(DomainUrlType urlType) {
		try {
			return bundle.getString(DomainUrlType.DOMAIN_NAME.getPortUrl());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public enum UrlType {
		HTTP(0, "http"), ONEFORM(1, "oneform"), WORKFLOW(2, "workflow"), MATCHENGINE(3, "matchengine"),
		ELIGIBILITY(4, "eligibility"), NOTIFICATION(5, "notification"), ANALYZER(6, "analyzer"),
		THIRDPARTY(7, "thirdparty"), AUTH(8, "auth"), GST(9, "gst"), USERS(10, "users"), CIBIL(11, "cibil"),
		REPORTS(12, "reports"), PAYMENT_GATEWAY(13, "payment_gateway"), DMS(14, "dms"), SCORING(15, "scoring"),
		ITR(16, "itr"), OTP(17, "otp"), PROFILE(18, "profile"), ITRSCRAPE(19, "itrscrape"),
		ITRSCRAPEPDF(20, "itrscrapepdf"),LOANS(21, "loans");

		UrlType(int id, String portUrl) {
			this.id = id;
			this.portUrl = portUrl;
		}

		private final int id;

		private final String portUrl;

		public int getId() {
			return id;
		}

		public String getPortUrl() {
			return portUrl;
		}
	}

	public enum DomainUrlType {

		DOMAIN_NAME(30, "domainName"), DOMAIN_URL_ONEFORM(31, "domainUrloneform"),
		DOMAIN_URL_WORKFLOW(32, "domainUrlworkflow"), DOMAIN_URL_MATCHENGINE(33, "domainUrlmatchengine"),
		DOMAIN_URL_ELIGIBILITY(34, "domainUrleligibility"), DOMAIN_URL_NOTIFICATION(35, "domainUrlnotification"),
		DOMAIN_URL_ANALYZER(36, "domainUrlanalyzer"), DOMAIN_URL_THIRDPARTY(37, "domainUrlthirdparty"),
		DOMAIN_URL_AUTH(38, "domainUrlauth"), DOMAIN_URL_GST(39, "domainUrlgst"),
		DOMAIN_URL_USERS(40, "domainUrlusers"), DOMAIN_URL_CIBIL(41, "domainUrlcibil"),
		DOMAIN_URL_REPORTS(42, "domainUrlreports"), DOMAIN_URL_PAYMENT_GATEWAY(43, "domainUrlpayment_gateway"),
		DOMAIN_URL_CONNECT(44, "domainUrlconnect"), DOMAIN_URL_DMS(45, "domainUrldms"),
		DOMAIN_URL_SCORING(46, "domainUrlscoring"), DOMAIN_URL_ITR(47, "domainUrlitr"),
		DOMAIN_URL_OTP(48, "domainUrlotp"), DOMAIN_URL_EKYC(49, "domainUrlekyc"),
		DOMAIN_URL_ADMIN(50, "domainUrlAdmin"), DOMAIN_URL_PROFILE(51, "domainUrlProfile"),
		DOMAIN_URL_PENNYDROPAPI(52, "domainUrlPennydropApi"),
		DOMAIN_URL_ANALYZERREPORTS(53, "domainUrlAnalyzerReports"),
		DOMAIN_URL_LOANS(54, "domainUrlloans");

		DomainUrlType(int id, String portUrl) {

			this.id = id;
			this.portUrl = portUrl;
		}

		private final int id;

		private final String portUrl;

		public int getId() {
			return id;
		}

		public String getPortUrl() {
			return portUrl;
		}
	}

}
