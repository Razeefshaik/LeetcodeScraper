package com.LeetcodeScrape.Leetcodescrape.util;

import com.LeetcodeScrape.Leetcodescrape.model.Submission;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CsvUtil {

    public static void writeToCsv(List<Submission> list) throws IOException {

        FileWriter writer = new FileWriter("solved_problems.csv", true);

        writer.append("Title,Slug\n");

        for (Submission s : list) {
            writer.append(s.getTitle())
                    .append(",")
                    .append(s.getTitleSlug())
                    .append("\n");
        }

        writer.flush();
        writer.close();
    }
}