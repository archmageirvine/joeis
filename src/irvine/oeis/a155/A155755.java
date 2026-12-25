package irvine.oeis.a155;

import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A155755 Triangle T(n, k) = A143491(n+2, k+2) + A143491(n+2, n-k+2), read by rows.
 * @author Gregory Morse
 */
public class A155755 extends PolynomialNumeratorRows {

  private static Z[] polynomial(final int n) {
    Z[] row = {Z.ONE};
    for (int k = 2; k <= n + 1; ++k) {
      row = product(row, new Z[] {Z.valueOf(k), Z.ONE});
    }
    final Z[] result = new Z[row.length];
    for (int k = 0; k < row.length; ++k) {
      result[k] = row[k].add(row[n - k]);
    }
    return result;
  }

  /** Construct the sequence. */
  public A155755() {
    super(0, 0, A155755::polynomial);
  }
}
