package irvine.oeis.a132;

import irvine.math.z.Z;
import irvine.oeis.a101.A101479;

/**
 * A132620 Triangle T, read by rows, where antidiagonal k of T = antidiagonal k-1 of T^k (after appending '1' for even k) for k&gt;0, with T(n,n)=1 for n&gt;=0.
 * @author Gregory Morse
 */
public class A132620 extends A101479 {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    for (int k = 0; k < n; ++k) {
      row[k] = powerRow(n - 1, Z.valueOf(n + k))[k];
    }
    row[n] = Z.ONE;
    return row;
  }
}
