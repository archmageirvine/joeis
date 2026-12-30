package irvine.oeis.a136;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A136704 Number of Lyndon words on {1,2,3} with an odd number of 1's and an odd number of 2's.
 * @author Gregory Morse
 */
public class A136704 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    // Both letter counts are odd, so only odd repetition counts contribute.
    for (final Z d : Jaguar.factor(mN).divisors()) {
      if (d.isOdd()) {
        final int k = mN / d.intValueExact();
        sum = sum.add(Z.THREE.pow(k).subtract((k & 1) == 0 ? 1 : 3).multiply(Functions.MOBIUS.i(d)));
      }
    }
    return sum.divide(4L * mN);
  }
}
