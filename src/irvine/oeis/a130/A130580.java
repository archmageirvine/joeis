package irvine.oeis.a130;

import irvine.math.z.Z;
import irvine.oeis.a101.A101479;

/**
 * A130580 Triangle, read by rows, where column k = column 0 (shifted) of matrix power T^(k+1) for k&gt;=0, with T(0,0)=1.
 * @author Gregory Morse
 */
public class A130580 extends A101479 {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[0] = Z.ONE;
    for (int k = 1; k < n; ++k) {
      row[k] = powerRow(n - k - 1, Z.valueOf(k + 1))[0];
    }
    row[n] = Z.ONE;
    return row;
  }
}
