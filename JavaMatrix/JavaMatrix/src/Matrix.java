import java.util.Scanner;

public class Matrix {

    private int rows, cols;
    private int[][] data;

    public Matrix(int rows, int cols) {
        this.cols = cols;
        this.rows = rows;
        this.data = new int[rows][cols];
    }

    public void setData(int row, int col, int value) {
        data[row][col] = value;
    }

    public static Matrix add(Matrix m1, Matrix m2) {
        if(m1.rows != m2.rows || m1.cols != m2.cols) {
            throw new IllegalArgumentException();
        }

        Matrix result = new Matrix(m1.rows, m1.cols);
        for(int i = 0; i < m1.rows; ++i) {
            for(int j = 0; j < m1.cols; ++j) {
                result.data[i][j] = m1.data[i][j] + m2.data[i][j];
            }
        }
        return result;
    }

    public static Matrix sub(Matrix m1, Matrix m2) {
        if(m1.rows != m2.rows || m1.cols != m2.cols) throw new IllegalArgumentException();

        Matrix result = new Matrix(m1.rows, m1.cols);
        for(int i = 0; i < m1.rows; ++i) {
            for(int j = 0; j < m1.cols; ++j) {
                result.data[i][j] = m1.data[i][j] - m2.data[i][j];
            }
        }
        return result;
    }

    public static Matrix prod(Matrix m1, Matrix m2) {
        if(m1.cols != m2.rows) throw new IllegalArgumentException();

        Matrix result = new Matrix(m1.rows, m1.cols);
        for(int i = 0; i < m1.rows; ++i) {
            for(int j = 0; j < m1.cols; ++j) {
                int sum = 0;
                for(int k = 0; k < m1.cols; ++k) {
                    sum += m1.data[i][k] * m2.data[k][j];
                }
                result.data[i][j] = sum;
            }
        }
        return result;
    }

    public void print() {
        for(int i = 0; i < rows; ++i) {
            for(int j = 0; j < cols; ++j) {
                System.out.print(data[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter dimensions for first Matrix (rows, cols): ");
        int r1 = in.nextInt();
        int c1 = in.nextInt();
        Matrix m1 = createMatrix(r1, c1, in, "first Matrix");

        System.out.println("Enter dimension for second Matrix(rows, cols): ");
        int r2 = in.nextInt();
        int c2 = in.nextInt();
        Matrix m2 = createMatrix(r2, c2, in, "second Matrix");

        System.out.println("Results: ");
        Matrix sum = add(m1, m2);
        sum.print();
        System.out.println();
        Matrix sub = sub(m1, m2);
        sub.print();
        System.out.println();
        Matrix prod = prod(m1, m2);
        prod.print();
    }

    public static Matrix createMatrix(int r, int c, Scanner in, String m) {
        Matrix matrix = new Matrix(r, c);
        System.out.println("Enter " + m + " elements (" + r + "x" + c + "): ");
        for(int i = 0; i < r; ++i) {
            for(int j = 0; j < c; ++j) {
                System.out.println("Enter element at [" + i + "][" + j + "]: ");
                matrix.setData(i, j, in.nextInt());
            }
        }
        return matrix;
    }
}