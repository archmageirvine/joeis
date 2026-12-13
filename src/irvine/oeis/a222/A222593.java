package irvine.oeis.a222;

import irvine.math.z.Z;
import irvine.oeis.GaussianTaxicab;
import irvine.oeis.Sequence1;

/**
 * A222593 Pairs of numbers (a,b) such that a + b*I is a first-quadrant Gaussian prime, ordered by a+b and then a.
 * @author Gregory Morse
 */
public class A222593 extends Sequence1 {

  private final GaussianTaxicab mPrime = new GaussianTaxicab();
  private long mSum = 1;
  private long mA = -1;
  private Z mPending = null;

  @Override
  public Z next() {
    if (mPending != null) {
      final Z value = mPending;
      mPending = null;
      return value;
    }
    while (true) {
      if (++mA > mSum) {
        mA = 0;
        ++mSum;
      }
      if (mPrime.isPrime(mA, mSum - mA)) {
        mPending = Z.valueOf(mSum - mA);
        return Z.valueOf(mA);
      }
    }
  }
}
