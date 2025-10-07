package fis;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

import com.lowagie.text.DocumentException;

public class TestUrlRedmPourUE {
	
	  public static String getRedmineDate(String redmineUpdatedOnRequest, boolean encode) throws DocumentException {
	    	String unencodedRedmineUpdatedOn;
	    	if (redmineUpdatedOnRequest == null || redmineUpdatedOnRequest.isEmpty()) {
	    		String todayString = LocalDate.now()
	    		.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
	    		unencodedRedmineUpdatedOn = ">=" + todayString;
	    	} else {
	    		unencodedRedmineUpdatedOn =  redmineUpdatedOnRequest;
	    	}
	    	
	    	try {
				return encode ? URLEncoder.encode(unencodedRedmineUpdatedOn, StandardCharsets.UTF_8.toString()) : unencodedRedmineUpdatedOn;
			} catch (UnsupportedEncodingException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return null;
		}
	    
	  // 
	  
	  private static String encodeValue(String value) {
	        try {
				return URLEncoder.encode(value, StandardCharsets.UTF_8.toString());
			} catch (UnsupportedEncodingException e) {
				e.printStackTrace();
			}
	        return null;
	    }
	    
	  
	//
	 public static String getRedmineUrl(Integer offset, Integer limit, String api_host, String tracker_id, String status_id, String updated_on, String api_key) throws DocumentException {
	    	
	    	String baseUrl = String.format("https://%s/dossiers/issues.xml?", api_host);
	    	
	    	Map<String, String> requestParams = new HashMap<>();
	    	requestParams.put("offset", offset.toString());
	    	requestParams.put("limit", limit.toString());
	    	requestParams.put("tracker_id", tracker_id);
	    	requestParams.put("status_id", status_id);
	    	requestParams.put("updated_on", getRedmineDate(updated_on, false));
	    	requestParams.put("key", api_key);

	    	
	        String encodedURL = requestParams.keySet().stream().map(key -> key + "=" + encodeValue(requestParams.get(key)))
	        		.collect(Collectors.joining("&", baseUrl, ""));
	    	
	        System.out.println("APPEL API REDMINE: : " + encodedURL);
	        return encodedURL;
		}
	 
	 
	 public static void main(String[] args) {
		 int offset=0; int limit=100;String tracker_id="5";String status_id="19";
		 String api_rest="";
		 String key="9ef8b9ebc3d21808f60a9aa0d6a992e1abbc7a6c";
		 String updated_on="2025-01-22";
		 String api_host="esr-projets2.adc.education.fr";
		 try {
		 getRedmineUrl(offset,limit,api_host,tracker_id,status_id,updated_on,key);
		 }
	     catch (Exception e) {
	     }
	     }
	    
}

