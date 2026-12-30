package irvine.oeis.a129;

import irvine.math.z.Z;
import irvine.oeis.a101.A101479;

/**
 * A129100 Triangle T, read by rows, where column n of T = column 0 of T^(2^n) for n&gt;0, such that column 0 (A129092) equals the row sums of the prior row, starting with T(0,0)=1.
 * @author Gregory Morse
 */
public class A129100 extends A101479 {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[0] = n == 0 ? Z.ONE : Z.ZERO;
    for (int j = 0; j < n; ++j) {
      row[0] = row[0].add(get(n - 1, j));
    }
    for (int k = 1; k <= n; ++k) {
      row[k] = powerRow(n - k, Z.ONE.shiftLeft(k))[0];
    }
    return row;
  }
}
