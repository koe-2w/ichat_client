package com.example.myapplication.app;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.Dictionary;
import java.util.HashMap;
import java.util.Map;

public class Utils {
    public static JSONObject SerializeJson(Map<String, Object> data) {
        return new JSONObject(data);
    }

    public static JSONObject SerializeJson(String data) {
        try {
            return new JSONObject(data);
        } catch (JSONException e) { return null; }
    }

    public static String GetValue(JSONObject data, String key) {
        try {
            return data.getString(key);
        } catch (JSONException e) {
            return null;
        }
    }


    public static boolean IsExistsKey(JSONObject obj, String key) {
        try {
            obj.get(key);
            return true;
        } catch (JSONException e) { return false;}
    }



}
