package com.example.projectjava.utils;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class FlagUtils {

    private static final Map<String, String> countryMap = new HashMap<>();

    static {
        countryMap.put("American", "US");
        countryMap.put("British", "GB");
        countryMap.put("Canadian", "CA");
        countryMap.put("Chinese", "CN");
        countryMap.put("Croatian", "HR");
        countryMap.put("Dutch", "NL");
        countryMap.put("Egyptian", "EG");
        countryMap.put("Filipino", "PH");
        countryMap.put("French", "FR");
        countryMap.put("Greek", "GR");
        countryMap.put("Indian", "IN");
        countryMap.put("Irish", "IE");
        countryMap.put("Italian", "IT");
        countryMap.put("Jamaican", "JM");
        countryMap.put("Japanese", "JP");
        countryMap.put("Kenyan", "KE");
        countryMap.put("Malaysian", "MY");
        countryMap.put("Mexican", "MX");
        countryMap.put("Moroccan", "MA");
        countryMap.put("Polish", "PL");
        countryMap.put("Portuguese", "PT");
        countryMap.put("Russian", "RU");
        countryMap.put("Spanish", "ES");
        countryMap.put("Thai", "TH");
        countryMap.put("Tunisian", "TN");
        countryMap.put("Turkish", "TR");
        countryMap.put("Ukrainian", "UA");
        countryMap.put("Vietnamese", "VN");
        countryMap.put("Algerian", "DZ");
        countryMap.put("Australian", "AU");
        countryMap.put("Argentinian", "AR");
        countryMap.put("Norwegian", "NO");
        countryMap.put("Saudi Arabian", "SA");
        countryMap.put("Syrian", "SY");
        countryMap.put("Uruguayan", "UY");
        countryMap.put("Venezulan", "VE");
        countryMap.put("Slovakian", "SK");
    }

    public static String getFlag(String areaName) {

        String countryCode = countryMap.get(areaName);

        if (countryCode == null) return "";

        int firstLetter = countryCode.charAt(0) - 'A' + 0x1F1E6;
        int secondLetter = countryCode.charAt(1) - 'A' + 0x1F1E6;

        return new String(Character.toChars(firstLetter)) +
                new String(Character.toChars(secondLetter));
    }
}