package irvine.oeis.a284;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A284551 Triangular array read by rows, demonstrating that the difference between a pentagonal number (left edge of triangle) and a square (right edge) is a triangular number.
 * @author Gregory Morse
 */
public class A284551 extends LambdaTable {

  /** Construct the sequence. */
  public A284551() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> {
      final Q value = new Q(Z.valueOf(3).multiply(n).subtract(1).multiply(n).subtract(Z.valueOf(k).subtract(1)
        .multiply(k)), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
