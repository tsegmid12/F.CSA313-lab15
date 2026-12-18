package mn.edu.must.sqat;

/**
 * Лаб 15 — Энгийн тооны машин.
 *
 * <p>Эхлэлийн код: add, subtract бэлэн байгаа.
 * PR #1-ээр multiply, divide-ыг тесттэй нь хамт нэмнэ.</p>
 */
public final class Calculator {

    /** Хоёр тооны нийлбэр. */
    public int add(int a, int b) {
        return a + b;
    }

    /** Хоёр тооны ялгавар. */
    public int subtract(int a, int b) {
        return a - b;
    }

    /** Үржвэр; int-д багтахгүй бол ArithmeticException шиднэ. */
    public int multiply(int a, int b) {
        return Math.multiplyExact(a, b);
    }

    /**
     * Хоёр бүхэл тоог хувааж, үр дүнг тэг рүү тайрна.
     *
     * @param a хуваагдагч
     * @param b хуваагч
     * @return бүхэл хуваалтын үр дүн
     * @throws IllegalArgumentException b тэг бол
     * @throws ArithmeticException үр дүн int хязгаарт багтахгүй бол
     */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("0-д хуваах боломжгүй");
        }
        if (a == Integer.MIN_VALUE && b == -1) {
            throw new ArithmeticException("Хуваалтын үр дүн int хязгаараас хэтэрлээ");
        }
        return a / b;
    }

    public double percentOf(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a * 100.0 / b;
    }
}
