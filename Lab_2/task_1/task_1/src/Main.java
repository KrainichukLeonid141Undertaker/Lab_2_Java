
public class Main {

    public static class Fraction {
        public long integerPart;
        public short fractionalPart;

        public Fraction(long integerPart, short fractionalPart) {
            this.integerPart = integerPart;
            this.fractionalPart = (short) Math.abs(fractionalPart % 1000);
        }

        public Fraction add(Fraction other) {
            long newIntegerPart = this.integerPart + other.integerPart;
            short newFractionalPart = (short) (this.fractionalPart + other.fractionalPart);

            if (newFractionalPart >= 1000) {
                newIntegerPart += newFractionalPart / 1000;
                newFractionalPart = (short) (newFractionalPart % 1000);
            }

            return new Fraction(newIntegerPart, newFractionalPart);
        }

        public Fraction subtract(Fraction other) {
            long newIntegerPart = this.integerPart - other.integerPart;
            short newFractionalPart = (short) (this.fractionalPart - other.fractionalPart);

            if (newFractionalPart < 0) {
                newIntegerPart--;
                newFractionalPart = (short) (1000 + newFractionalPart);
            }

            return new Fraction(newIntegerPart, newFractionalPart);
        }

        public Fraction multiply(Fraction other) {
            double thisValue = this.integerPart + this.fractionalPart / 1000.0;
            double otherValue = other.integerPart + other.fractionalPart / 1000.0;
            double result = thisValue * otherValue;

            long newIntegerPart = (long) result;
            short newFractionalPart = (short) ((result - newIntegerPart) * 1000);

            return new Fraction(newIntegerPart, newFractionalPart);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Fraction)) return false;
            Fraction other = (Fraction) obj;
            return this.integerPart == other.integerPart && this.fractionalPart == other.fractionalPart;
        }

        public int compareTo(Fraction other) {
            if (this.integerPart != other.integerPart) {
                return Long.compare(this.integerPart, other.integerPart);
            }
            return Short.compare(this.fractionalPart, other.fractionalPart);
        }

        @Override
        public String toString() {
            return integerPart + "." + String.format("%03d", fractionalPart);
        }

        public long getIntegerPart() {
            return integerPart;
        }

        public void setIntegerPart(long integerPart) {
            this.integerPart = integerPart;
        }

        public short getFractionalPart() {
            return fractionalPart;
        }

        public void setFractionalPart(short fractionalPart) {
            this.fractionalPart = (short) Math.abs(fractionalPart % 1000);
        }
    }

    public static void main(String[] args) {

        Fraction f1 = new Fraction(5, (short) 250);
        Fraction f2 = new Fraction(3, (short) 750);

        System.out.println("f1 = " + f1);
        System.out.println("f2 = " + f2);
        System.out.println("Addition: " + f1.add(f2));
        System.out.println("Subtraction: " + f1.subtract(f2));
        System.out.println("Multiplication: " + f1.multiply(f2));
        System.out.println("f1 equals f2? " + f1.equals(f2));
        System.out.println("Comparison of f1 and f2: " + (f1.compareTo(f2) > 0 ? "f1 > f2" : "f1 <= f2"));
    }
}
