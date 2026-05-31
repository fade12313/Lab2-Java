/**
 * Лабораторна робота №2 — Масиви в Java
 *
 * Залікова книжка: 5601
 *   C5  = 5601 % 5  = 1  → C = B^T (транспонування)
 *   C7  = 5601 % 7  = 1  → тип елементів: byte
 *   C11 = 5601 % 11 = 2  → сума найбільших елементів кожного стовпця матриці C
 */
public class Lab2 {

    /** Генерує матрицю rows×cols із випадковими значеннями типу byte [-50, 50]. */
    static byte[][] generateMatrix(int rows, int cols) {
        byte[][] m = new byte[rows][cols];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                m[i][j] = (byte) ((int) (Math.random() * 101) - 50);
        return m;
    }

    /** Виводить матрицю на екран. */
    static void printMatrix(String name, byte[][] m) {
        System.out.println("Матриця " + name + " (" + m.length + "x" + m[0].length + "):");
        for (byte[] row : m) {
            System.out.print("  [");
            for (byte val : row)
                System.out.printf(" %4d", val);
            System.out.println(" ]");
        }
        System.out.println();
    }

    /**
     * Дія 1 (C5=1): C = B^T — транспонування матриці B.
     *
     * @param b вхідна матриця rows×cols
     * @return  транспонована матриця cols×rows
     */
    static byte[][] transpose(byte[][] b) {
        int rows = b.length;
        int cols = b[0].length;
        byte[][] c = new byte[cols][rows];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                c[j][i] = b[i][j];
        return c;
    }

    /**
     * Дія 2 (C11=2): обчислює суму найбільших елементів кожного стовпця матриці c.
     *
     * @param c матриця типу byte
     * @return  сума максимальних елементів по стовпцях
     */
    static long sumOfColMaximums(byte[][] c) {
        int rows = c.length;
        int cols = c[0].length;
        long sum = 0;
        for (int j = 0; j < cols; j++) {
            byte maxVal = c[0][j];
            for (int i = 1; i < rows; i++)
                if (c[i][j] > maxVal)
                    maxVal = c[i][j];
            System.out.printf("  Стовпець %d: макс = %d%n", j, maxVal);
            sum += maxVal;
        }
        return sum;
    }

    /**
     * Головний виконавчий метод.
     * Виконує всі дії лабораторної:
     *   1. Генерує матрицю B типу byte.
     *   2. Обчислює C = B^T (транспонування, C5=1).
     *   3. Знаходить суму найбільших елементів кожного стовпця C (C11=2).
     *   4. Виводить результати на екран.
     */
    public static void execute() {
        // Параметри варіанту
        final int C5  = 1;  // транспонування
        final int C7  = 1;  // тип byte
        final int C11 = 2;  // сума макс. по стовпцях

        // Розмір матриці
        final int ROWS = 4;
        final int COLS = 5;

        System.out.println("Лабораторна робота №2 | Залікова: 5601");
        System.out.printf("C5=%d, C7=%d (byte), C11=%d%n%n", C5, C7, C11);

        // Крок 1: генерація матриці B
        byte[][] b = generateMatrix(ROWS, COLS);
        printMatrix("B", b);

        // Крок 2 (C5=1): C = B^T
        System.out.println("Дія 1 (C5=1): C = B^T");
        byte[][] c = transpose(b);
        printMatrix("C = B^T", c);

        // Крок 3 (C11=2): сума найбільших елементів кожного стовпця C
        System.out.println("Дія 2 (C11=2): сума найбільших елементів кожного стовпця C");
        long result = sumOfColMaximums(c);
        System.out.printf("%nРезультат = %d%n", result);
    }

    public static void main(String[] args) {
        try {
            execute();
        } catch (Exception e) {
            System.err.println("Помилка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
