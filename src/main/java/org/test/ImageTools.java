package org.test;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ImageTools {
    public static double[][] readImage(String fileName) throws IOException {
        // Загружаем изображение
        BufferedImage image = ImageIO.read(new File(fileName));

        // Получаем размеры изображения
        int width = image.getWidth();
        int height = image.getHeight();

        // Создаем матрицу для хранения пикселей
        double[][] pixelMatrix = new double[height][width];

        // Заполняем матрицу значениями пикселей
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int pixel = image.getRGB(x, y);
                int a = ((pixel >> 24) & 0xff);
                int r = ((pixel >> 16) & 0xff);
                int g = ((pixel >> 8) & 0xff);
                int b = (pixel & 0xff);
                int aver = ((r + b + g) / 3);
                pixelMatrix[y][x] = aver / 255d;
            }
        }
        return pixelMatrix;
    }


    public static int assemblePixel(int alpha, int red, int green, int blue) {
        int a = (alpha & 0xff) << 24;
        int r = (red & 0xff) << 16;
        int g = (green & 0xff) << 8;
        int b = (blue & 0xff);

        return a | r | g | b;
    }

    public static void writeImage(String fileName, double[][] image) throws IOException {
        int width = image[0].length;
        int height = image.length;
        BufferedImage result = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                double color = image[y][x];
                color = Math.max(color, 0d);
                color = Math.min(color, 1d);
                int intensity = (int)Math.ceil(color * 255);
                int pixel = assemblePixel(255, intensity, intensity, intensity);
                result.setRGB(x, y, pixel);
            }
        }

        ImageIO.write(result, "png", new File(fileName));
    }
}
