package org.example;

public class Main {
    public static void printFigure(int h, int w) {
        for (int row = 0; row < h; row++) { // внешний цикл для перебора строк
            int width = w - row; // ширина текущей строки (уменьшается с каждой строкой)

            for (int col = 0; col < width; col++) {
                if (row % 4 == 0) {
                    // строки 0, 4, 8...
                    if (col % 2 == 0) {
                        System.out.print("a");
                    } else {
                        System.out.print("b");
                    }
                } else if (row % 4 == 1) {
                    // строки 1, 5, 9...
                    if (col % 4 == 0 || col % 4 == 1) {
                        System.out.print("c");
                    } else {
                        System.out.print("d");
                    }
                } else if (row % 4 == 2) {
                    // строки 2, 6, 10...
                    if (col % 2 == 0) {
                        System.out.print("b");
                    } else {
                        System.out.print("a");
                    }
                } else {
                    // строки 3, 7, 11...
                    if (col % 4 == 0 || col % 4 == 1) {
                        System.out.print("d");
                    } else {
                        System.out.print("c");
                    }
                }
            }
            System.out.println();  // переход на новую строку после завершения цикла
        }
    }

    public static void main(String[] args) {
        printFigure(6, 10);
    }
}