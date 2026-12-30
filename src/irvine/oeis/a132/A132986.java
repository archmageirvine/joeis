package irvine.oeis.a132;

import irvine.math.z.Z;
import irvine.oeis.a101.A101479;

/**
 * A132986 Triangle, read by rows, where row n of T = row n-1 of T^n (shift right 1 column) with T(n,0)=T(n,1) for n&gt;0.
 * @author Gregory Morse
 */
public class A132986 extends A101479 {

  @Override
  protected Z[] computeRow(final int n) {
    if (n == 0) {
      return new Z[] {Z.ONE};
    }
    final Z[] row = new Z[n + 1];
    System.arraycopy(powerRow(n - 1, Z.valueOf(n)), 0, row, 1, n);
    row[0] = row[1];
    return row;
  }
}
