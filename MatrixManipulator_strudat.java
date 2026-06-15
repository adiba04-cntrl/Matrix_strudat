import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class MatrixManipulator_strudat {
    private static int[][] matrix;
    private static int rows;
    private static int cols;
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        inputMatrix();
        
        boolean running = true;
        while (running) {
            printCurrentMatrix();
            displayMenu();
            System.out.print("Pilih menu (contoh: 1-a, 2-c, 5, 6): ");
            String choice = scanner.next().toLowerCase().trim();

            switch (choice) {
                case "1-a":
                    sortRowWise();
                    System.out.println("\n[INFO] Matriks berhasil di-sort per baris.");
                    break;
                case "1-b":
                    sortColumnWise();
                    System.out.println("\n[INFO] Matriks berhasil di-sort per kolom.");
                    break;
                case "2-a":
                    rotateBoundary(true); // true = Clockwise
                    System.out.println("\n[INFO] Matriks berhasil diputar searah jarum jam sebesar 1 elemen.");
                    break;
                case "2-b":
                    rotateBoundary(false); // false = Counter-Clockwise
                    System.out.println("\n[INFO] Matriks berhasil diputar berlawanan arah jarum jam sebesar 1 elemen.");
                    break;
                case "2-c":
                    rotate90();
                    System.out.println("\n[INFO] Matriks berhasil diputar 90 derajat.");
                    break;
                case "2-d":
                    rotate180();
                    System.out.println("\n[INFO] Matriks berhasil diputar 180 derajat.");
                    break;
                case "3-a":
                    System.out.print("\nRow-wise traversal: ");
                    traverseRowWise();
                    System.out.println();
                    break;
                case "3-b":
                    System.out.print("\nColumn-wise traversal: ");
                    traverseColumnWise();
                    System.out.println();
                    break;
                case "4":
                    System.out.print("\nSpiral traversal: ");
                    printSpiral();
                    System.out.println();
                    break;
                case "5":
                    transposeMatrix();
                    System.out.println("\n[INFO] Matriks berhasil di-transpose.");
                    break;
                case "6":
                    running = false;
                    System.out.println("\nTerima kasih! Program selesai.");
                    break;
                default:
                    System.out.println("\n[ERROR] Menu tidak valid. Silakan coba lagi.");
            }
        }
    }

    private static void inputMatrix() {
        System.out.print("Masukkan jumlah baris: ");
        rows = scanner.nextInt();
        System.out.print("Masukkan jumlah kolom: ");
        cols = scanner.nextInt();

        matrix = new int[rows][cols];
        System.out.println("Masukkan elemen matriks:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.printf("Matriks[%d][%d]: ", i, j);
                matrix[i][j] = scanner.nextInt();
            }
        }
    }

    private static void printCurrentMatrix() {
        System.out.println("\n=======================");
        System.out.println("   MATRIKS SAAT INI");
        System.out.println("=======================");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println("=======================");
    }

    private static void displayMenu() {
        System.out.println("MENU MANIPULASI MATRIKS:");
        System.out.println("1-a. Sort the matrix row-wise");
        System.out.println("1-b. Sort the matrix column-wise");
        System.out.println("2-a. Rotate Matrix Clockwise by 1");
        System.out.println("2-b. Rotate Matrix Counter-Clockwise by 1");
        System.out.println("2-c. Rotate a matrix by 90");
        System.out.println("2-d. Rotate a matrix by 180");
        System.out.println("3-a. Row-wise traversal of matrix");
        System.out.println("3-b. Column-wise traversal of matrix");
        System.out.println("4.   Print matrix in spiral form");
        System.out.println("5.   Transpose matrix");
        System.out.println("6.   Quit");
    }

    private static void sortRowWise() {
        for (int i = 0; i < rows; i++) {
            Arrays.sort(matrix[i]);
        }
    }

    private static void sortColumnWise() {
        for (int j = 0; j < cols; j++) {
            int[] temp = new int[rows];
            for (int i = 0; i < rows; i++) {
                temp[i] = matrix[i][j];
            }
            Arrays.sort(temp);
            for (int i = 0; i < rows; i++) {
                matrix[i][j] = temp[i];
            }
        }
    }

    // Fungsi Gabungan Baru untuk 2-a dan 2-b (Menggunakan pendekatan List Linear - Dijamin Anti Crash)
    private static void rotateBoundary(boolean clockwise) {
        if (rows <= 1 || cols <= 1) return;

        int rStart = 0, rEnd = rows - 1;
        int cStart = 0, cEnd = cols - 1;

        while (rStart < rEnd && cStart < cEnd) {
            List<Integer> boundaryElements = new ArrayList<>();

            // 1. Ambil baris atas
            for (int j = cStart; j <= cEnd; j++) boundaryElements.add(matrix[rStart][j]);
            // 2. Ambil kolom kanan
            for (int i = rStart + 1; i <= rEnd; i++) boundaryElements.add(matrix[i][cEnd]);
            // 3. Ambil baris bawah
            for (int j = cEnd - 1; j >= cStart; j--) boundaryElements.add(matrix[rEnd][j]);
            // 4. Ambil kolom kiri
            for (int i = rEnd - 1; i > rStart; i--) boundaryElements.add(matrix[i][cStart]);

            int size = boundaryElements.size();
            if (size == 0) break;

            // Lakukan pergeseran posisi (Shift) pada List
            List<Integer> rotated = new ArrayList<>(boundaryElements);
            if (clockwise) {
                // Searah jarum jam: elemen terakhir jadi yang pertama
                rotated.set(0, boundaryElements.get(size - 1));
                for (int i = 1; i < size; i++) {
                    rotated.set(i, boundaryElements.get(i - 1));
                }
            } else {
                // Berlawanan jarum jam: elemen pertama jadi yang terakhir
                for (int i = 0; i < size - 1; i++) {
                    rotated.set(i, boundaryElements.get(i + 1));
                }
                rotated.set(size - 1, boundaryElements.get(0));
            }

            // Kembalikan data yang sudah digeser ke matriks asli
            int idx = 0;
            for (int j = cStart; j <= cEnd; j++) matrix[rStart][j] = rotated.get(idx++);
            for (int i = rStart + 1; i <= rEnd; i++) matrix[i][cEnd] = rotated.get(idx++);
            for (int j = cEnd - 1; j >= cStart; j--) matrix[rEnd][j] = rotated.get(idx++);
            for (int i = rEnd - 1; i > rStart; i--) matrix[i][cStart] = rotated.get(idx++);

            // Masuk ke lapisan kulit bagian dalam
            rStart++; rEnd--;
            cStart++; cEnd--;
        }
    }

    private static void rotate90() {
        int[][] result = new int[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[j][rows - 1 - i] = matrix[i][j];
            }
        }
        matrix = result;
        int temp = rows;
        rows = cols;
        cols = temp;
    }

    private static void rotate180() {
        int[][] result = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[rows - 1 - i][cols - 1 - j] = matrix[i][j];
            }
        }
        matrix = result;
    }

    private static void traverseRowWise() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] + " ");
            }
        }
    }

    private static void traverseColumnWise() {
        for (int j = 0; j < cols; j++) {
            for (int i = 0; i < rows; i++) {
                System.out.print(matrix[i][j] + " ");
            }
        }
    }

    private static void printSpiral() {
        int rStart = 0, rEnd = rows - 1;
        int cStart = 0, cEnd = cols - 1;

        while (rStart <= rEnd && cStart <= cEnd) {
            for (int j = cStart; j <= cEnd; j++) System.out.print(matrix[rStart][j] + " ");
            rStart++;

            for (int i = rStart; i <= rEnd; i++) System.out.print(matrix[i][cEnd] + " ");
            cEnd--;

            if (rStart <= rEnd) {
                for (int j = cEnd; j >= cStart; j--) System.out.print(matrix[rEnd][j] + " ");
                rEnd--;
            }

            if (cStart <= cEnd) {
                for (int i = rEnd; i >= rStart; i--) System.out.print(matrix[i][cStart] + " ");
                cStart++;
            }
        }
    }

    private static void transposeMatrix() {
        int[][] result = new int[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[j][i] = matrix[i][j];
            }
        }
        matrix = result;
        int temp = rows;
        rows = cols;
        cols = temp;
    }
}