package com.ravii.journalApp.utility;

import java.util.UUID;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

public class Utilities {

    public static long generateLongID(){
        return UUID.randomUUID().getLeastSignificantBits() & Long.MAX_VALUE;
    }

    public static boolean isEmpty(Object obj) {
        if (obj == null) {
            return true;
        }

        if (obj instanceof String str) {
            return str.trim().isEmpty();
        }

        if (obj instanceof java.util.Collection<?> collection) {
            return collection.isEmpty();
        }

        if (obj instanceof java.util.Map<?, ?> map) {
            return map.isEmpty();
        }

        if (obj.getClass().isArray()) {
            return java.lang.reflect.Array.getLength(obj) == 0;
        }

        if (obj instanceof java.util.Optional<?> optional) {
            return optional.isEmpty();
        }

        return obj.toString().trim().isEmpty();
    }
    
    public static String getTagValueFromXML(String xmlData, String tagName) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(new java.io.ByteArrayInputStream(xmlData.getBytes()));
            NodeList nodeList = document.getElementsByTagName(tagName);
            if (nodeList.getLength() > 0) {
                return nodeList.item(0).getTextContent();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}