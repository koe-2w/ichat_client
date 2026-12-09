package com.example.myapplication.app.net;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class TcpAdapter {
    private Socket socket;
    private PrintWriter writer;
    private BufferedReader reader;
    public void Connect(String host, Integer port) {
        try {
            socket = new Socket(host, port);
            writer = new PrintWriter(socket.getOutputStream(), true);
            reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        } catch (IOException e) {}
    }

    public void Disconnect() {
        try {
            reader.close();
            writer.close();
            socket.close();
        } catch (IOException e) {}

    }

    public void SendPack(String data) {
        writer.write(data.length());
        writer.write(data);
    }

    public void SpecialSend(String data) {
        writer.write(data);
    }

    public String SpecialReceive() {
        char[] buff = new char[256];
        try {
            reader.read(buff, 0, 256);
        } catch (IOException e) {}
        return new String(buff);
    }

    public String ReceivePack() {
        char[] buff = new char[4];

        try {
            reader.read(buff, 0, buff.length);
            int size = Integer.parseInt(new String(buff));

            buff = new char[size];
            reader.read(buff, 0, size);
        } catch (IOException e) {}

        return new String(buff);
    }

}
