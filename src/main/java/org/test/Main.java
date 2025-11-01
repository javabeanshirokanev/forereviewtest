package org.test;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            double[][] source = ImageTools.readImage("image.png");
            double[][] result = process(source);
            ImageTools.writeImage("result.png", result);
        } catch (IOException e) {
            System.out.println(e);
        }
    }

    private static double[][] process(double[][] input) {
        double[][] result = new double[input.length][input[0].length];
        for (int i = 0; i < input.length; i++) {
            for (int j = 0; j < input[0].length; j++) {
                result[i][j] = input[i][j] * 5;
            }
        }
        return result;
    }
}