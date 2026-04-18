package com.LeetcodeScrape.Leetcodescrape.util;

import java.io.*;

public class ProgressUtil {

    private static final String DIR = "progress/";

    static {
        new File(DIR).mkdirs(); // create folder if not exists
    }

    public static int loadOffset(String username) {
        try {
            File file = new File(DIR + username + ".txt");
            if (!file.exists()) return 0;

            BufferedReader br = new BufferedReader(new FileReader(file));
            return Integer.parseInt(br.readLine());
        } catch (Exception e) {
            return 0;
        }
    }

    public static void saveOffset(String username, int offset) {
        try (FileWriter writer = new FileWriter(DIR + username + ".txt")) {
            writer.write(String.valueOf(offset));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}