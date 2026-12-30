package irvine.oeis.a135;

import irvine.math.z.Z;
import irvine.oeis.a101.A101479;

/**
 * A135902 Triangle T, read by rows, where column k of T = column 0 of T^(k+1) for k&gt;0, with column 0 of T = column 0 of T^3 shift right.
 * @author Gregory Morse
 */
public class A135902 extends A101479 {

  private final int mPower;

  protected A135902(final int power) {
    mPower = power;
  }

  /** Construct the sequence. */
  public A135902() {
    this(3);
  }

  protected Z first(final int n, final Z[] row) {
    return powerRow(n - 1, Z.valueOf(mPower))[0];
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    // T(n,k) is entry (n-k,0) of T^(k+1), for k positive.
    for (int k = 1; k <= n; ++k) {
      Z sum = Z.ZERO;
      for (int j = 0; j <= n - k; ++j) {
        sum = sum.add(get(n - k, j).multiply(get(j + k - 1, k - 1)));
      }
      row[k] = sum;
    }
    row[0] = n == 0 ? Z.ONE : first(n, row);
    return row;
  }
}
