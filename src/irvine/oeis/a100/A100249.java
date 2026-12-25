package irvine.oeis.a100;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A100249 Antidiagonal sums of the slanted Catalan convolution table A100247.
 * @author Gregory Morse
 */
public class A100249 extends Sequence0 {
  private final A100247 mTable = new A100247();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z total = Z.ZERO;
    for (int k = 0; 3L * k <= 2L * mN; ++k) {
      total = total.add(mTable.triangleElement(mN - k, k));
    }
    return total;
  }
}
