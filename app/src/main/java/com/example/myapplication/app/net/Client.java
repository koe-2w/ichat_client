package com.example.myapplication.app.net;

import android.content.Context;
import android.os.AsyncTask;

import org.json.JSONObject;

import com.example.myapplication.app.Utils;
import com.example.myapplication.app.Models;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import com.example.myapplication.app.net.Requests;
import com.example.myapplication.app.Utils;
import com.example.myapplication.app.Config;
import com.example.myapplication.app.APISchema;

public class Client {

    private class Downloader extends AsyncTask<String, String, String> {
        @Override
        protected String doInBackground(String... params) {
            if (params.length > 1) {
                return Requests.POST(params[0], params[1]);
            }
            return Requests.GET(params[0]);
        }

        //The String that is returned in the doInBackground() method is sent to the
        // onPostExecute() method below. The String should contain JSON data.
        @Override
        protected void onPostExecute(String result) {
            JSONObject jsonObject = Utils.SerializeJson(result);
            //String price = jsonObject.getString("ask");

            //mPriceTextView.setText(price);
        }
    }

    private Map<String, Object> GetClientData() {
        Map<String, Object> map = new HashMap<>();

        ArrayList<ArrayList<String>> chats = new ArrayList<ArrayList<String>>();
        ArrayList<String> invites = new ArrayList<String>();

        chats.add(new ArrayList<>(Arrays.asList("chat_id", "message_id")));
        invites.add("");

        map.put("chats", chats);
        map.put("invites", invites);
        return map;
    }

    public void UpdateHandle() throws InterruptedException {
        Map<String, Object> data = GetClientData();
        String jsonData = Utils.SerializeJson(data).toString();

        while (true) {
            String response = Requests.POST(Config.target + APISchema.syncUpdate, jsonData);
            HandlePack(Utils.SerializeJson(response));
            //new Downloader().execute(Config.target + "/chats/sync_update", jsonData);
            TimeUnit.SECONDS.sleep(1);
        }
    }

    public void HandlePack(JSONObject pack) {
        if (!Utils.IsExistsKey(pack, "event")) {

        }



    }


    public Models.AuthStatus SignUp(String user_id, String key) {
        Map<String, Object> pack = Map.of(
            "user_id", user_id,
            "key", key
        );

        String jsonData = Utils.SerializeJson(pack).toString();
        String response = Requests.POST(Config.target + APISchema.signIn, jsonData);
        JSONObject answer = Utils.SerializeJson(response);

        String status = Utils.GetValue(answer, "status");
        if (!status.equals("ok")) {
            return Models.AuthStatus.SUCCESS;
        }
        return Models.AuthStatus.FAIL;
    }

    public Models.AuthStatus SignIn(String user_id, String nick, String key) {
        Map<String, Object> pack = Map.of(
            "user_id", user_id,
            "nick", nick,
            "key", key
        );

        String jsonData = Utils.SerializeJson(pack).toString();
        String response = Requests.POST(Config.target + APISchema.signUp, jsonData);
        JSONObject answer = Utils.SerializeJson(response);

        String status = Utils.GetValue(answer, "status");
        if (!status.equals("ok")) {
            return Models.AuthStatus.SUCCESS;
        }
        return Models.AuthStatus.FAIL;
    }
}
