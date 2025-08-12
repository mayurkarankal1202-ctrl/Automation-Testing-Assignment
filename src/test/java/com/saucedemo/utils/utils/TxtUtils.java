package com.saucedemo.utils.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TxtUtils {

    public static Object[][] getDataFromTxt(String filePath) {
        List<Object[]> data = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Assuming comma separated values for username,password
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    data.add(new Object[]{parts[0].trim(), parts[1].trim()});
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Convert List<Object[]> to Object[][]
        Object[][] dataArr = new Object[data.size()][2];
        for (int i = 0; i < data.size(); i++) {
            dataArr[i] = data.get(i);
        }

        return dataArr;
    }
}
