package irvine.oeis.a178;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a060.A060187;

/**
 * A178118 Antidiagonal sums of the triangle A060187.
 * @author Gregory Morse
 */
public class A178118 extends Sequence0 {

  private final A060187 mB = new A060187();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; 2 * k < mN; ++k) {
      sum = sum.add(mB.a(mN - k, k + 1));
    }
    return sum;
  }
}
