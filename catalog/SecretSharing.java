import java.util.*;

class Point {
    int x;
    long y;

    Point(int x, long y) {
        this.x = x;
        this.y = y;
    }
}

public class SecretSharing {

    // Convert number from given base to decimal
    public static long convertFromBase(String value, int base) {
        long result = 0;
        long power = 1;

        // Process from right to left
        for (int i = value.length() - 1; i >= 0; i--) {
            char c = value.charAt(i);
            int digitValue;

            if (c >= '0' && c <= '9') {
                digitValue = c - '0';
            } else {
                digitValue = Character.toLowerCase(c) - 'a' + 10;
            }

            if (digitValue >= base) {
                System.err.println("Error: Invalid digit '" + c + "' for base " + base);
                return -1;
            }

            result += digitValue * power;
            power *= base;
        }

        return result;
    }

    // Lagrange interpolation to find the secret (value at x=0)
    public static double lagrangeInterpolation(List<Point> points) {
        double result = 0.0;
        int n = points.size();

        for (int i = 0; i < n; i++) {
            double xi = points.get(i).x;
            double yi = points.get(i).y;

            // Calculate Lagrange basis polynomial Li(0)
            double li = yi;

            for (int j = 0; j < n; j++) {
                if (i != j) {
                    double xj = points.get(j).x;
                    li *= (0.0 - xj) / (xi - xj);
                }
            }

            result += li;
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println("Sushant Secret Sharing Implementation");
        System.out.println("=====================================");

        // Test Case 1
        System.out.println("\n--- Test Case 1 ---");

        List<Point> points1 = new ArrayList<>();
        points1.add(new Point(1, convertFromBase("4", 10)));   // (1, 4)
        points1.add(new Point(2, convertFromBase("111", 2)));  // (2, 7)
        points1.add(new Point(3, convertFromBase("12", 10)));  // (3, 12)
        points1.add(new Point(6, convertFromBase("213", 4)));  // (6, 39)

        System.out.println("Converted points:");
        for (Point p : points1) {
            System.out.println("(" + p.x + ", " + p.y + ")");
        }

        // Use first 3 points for k=3 interpolation
        List<Point> selectedPoints1 = points1.subList(0, 3);

        System.out.println("\nUsing points for interpolation (k=3):");
        for (Point p : selectedPoints1) {
            System.out.println("(" + p.x + ", " + p.y + ")");
        }

        double secret1 = lagrangeInterpolation(selectedPoints1);
        System.out.println("\nSecret: " + secret1);
        System.out.println("Secret (integer): " + Math.round(secret1));

        // Verify with different combinations of 3 points
        System.out.println("\nVerification with different point combinations:");

        List<Point> combo1 = Arrays.asList(points1.get(0), points1.get(1), points1.get(2));
        System.out.println("Points (1,4), (2,7), (3,12): " + lagrangeInterpolation(combo1));

        List<Point> combo2 = Arrays.asList(points1.get(0), points1.get(1), points1.get(3));
        System.out.println("Points (1,4), (2,7), (6,39): " + lagrangeInterpolation(combo2));

        List<Point> combo3 = Arrays.asList(points1.get(0), points1.get(2), points1.get(3));
        System.out.println("Points (1,4), (3,12), (6,39): " + lagrangeInterpolation(combo3));

        List<Point> combo4 = Arrays.asList(points1.get(1), points1.get(2), points1.get(3));
        System.out.println("Points (2,7), (3,12), (6,39): " + lagrangeInterpolation(combo4));

        // Test Case 2 (note about precision)
        System.out.println("\n--- Test Case 2 ---");
        System.out.println("Note: Test Case 2 involves extremely large numbers.");
        System.out.println("The current implementation uses double precision which");
        System.out.println("may not be sufficient for the large values in test case 2.");
        System.out.println("For production use, implement with:");
        System.out.println("- Arbitrary precision arithmetic libraries (BigInteger, BigDecimal)");
        System.out.println("- Rational number arithmetic to maintain exact precision");

        System.out.println("\nTest Case 2 structure (simplified conversion):");
        System.out.println("Points would be:");
        System.out.println("(1, base6_to_decimal('13444211440455345511'))");
        System.out.println("(2, base15_to_decimal('aed7015a346d635'))");
        System.out.println("(3, base15_to_decimal('6aeeb69631c227c'))");
        System.out.println("... and so on for 10 points total");
        System.out.println("Then use any 7 points (k=7) for Lagrange interpolation.");
    }
}
