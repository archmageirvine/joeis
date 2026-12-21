package irvine.oeis.a107;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A107667 Triangular matrix T, read by rows, that satisfies: T = D + SHIFT_LEFT(T^2) where SHIFT_LEFT shifts each row 1 place to the left and D is the diagonal matrix {1, 2, 3, ...}.
 * @author Gregory Morse
 */
public class A107667 extends CompletedRowTriangle {

  private final int mPower;

  /**
   * Construct the triangle.
   * @param power exponent of the shifted matrix power
   */
  protected A107667(final int power) {
    mPower = power;
  }

  /** Construct the sequence. */
  public A107667() {
    this(2);
  }

  @Override
  protected Z[] computeRow(final int n) {
    // Compute the last rows of T through T^power from right to left.
    final Z[][] rows = new Z[mPower][n + 1];
    for (int k = n; k >= 0; --k) {
      rows[0][k] = k == n ? Z.valueOf(n + 1) : rows[mPower - 1][k + 1];
      for (int r = 1; r < mPower; ++r) {
        Z sum = rows[r - 1][n].multiply(rows[0][k]);
        for (int j = k; j < n; ++j) {
          sum = sum.add(rows[r - 1][j].multiply(get(j, k)));
        }
        rows[r][k] = sum;
      }
    }
    return rows[0];
  }
}
