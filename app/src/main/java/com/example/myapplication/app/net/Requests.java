package com.example.myapplication.app.net;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;

public class Requests {
    private static URL CreateURL(String url) {
        try {
            return new URL(url);
        } catch (MalformedURLException e) {
            return null;
        }
    }

    private static HttpURLConnection OpenConnection(URL url) {
        try {
            return (HttpURLConnection) url.openConnection();
        } catch (IOException e) {
            return null;
        }
    }

    private static void InitConnection(HttpURLConnection connection, String method) {
        try {
            connection.setRequestMethod(method);
        } catch (ProtocolException e) {
            throw new RuntimeException(e);
        }
        connection.setDoOutput(true);
        connection.setConnectTimeout(5000);
        connection.setReadTimeout(5000);
    }

    private static String GetResponse(HttpURLConnection connection) {
        BufferedReader rd = null;
        try {
            rd = new BufferedReader(new InputStreamReader(connection.getInputStream()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        String content = "", line;
        while (true) {
            try {
                if ((line = rd.readLine()) == null) break;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            content += line + "\n";
        }
        return content;
    }

    private static void WriteData(HttpURLConnection con, String data) {
        OutputStreamWriter writer = null;
        try {
            writer = new OutputStreamWriter(con.getOutputStream());
            writer.write(data);
            writer.flush();
        } catch (IOException e) {}
    }

    private static HttpURLConnection MakeRequest(String url_, String method, String data) {
        URL url = CreateURL(url_);
        if (url == null) {
            return null;
        }
        HttpURLConnection connection = OpenConnection(url);
        if (connection == null) {
            return null;
        }

        InitConnection(connection, "GET");
        if (method.equals("POST")) {
            WriteData(connection, data);
        }
        try {
            connection.connect();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return connection;
    }

    public static String GET(String url) {
        HttpURLConnection connection = MakeRequest(url, "GET", null);
        return GetResponse(connection);
    }

    public static String POST(String url, String data) {
        HttpURLConnection connection = MakeRequest(url, "POST", data);
        return GetResponse(connection);
    }

}
