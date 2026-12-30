package irvine.oeis.a121;

import irvine.math.z.Z;
import irvine.oeis.a101.A101479;

/**
 * A121395 Triangle T, read by rows, where column k equals column k of T^(2^k) shift down 1 row, with T(n,n)=T(n+1,n)=1 for n&gt;=0.
 * @author Gregory Morse
 */
public class A121395 extends A101479 {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = Z.ONE;
    for (int k = 0; k < n; ++k) {
      row[k] = powerRow(n - 1, Z.ONE.shiftLeft(k))[k];
    }
    return row;
  }
}
