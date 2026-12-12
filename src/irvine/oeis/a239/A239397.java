package irvine.oeis.a239;

import irvine.math.z.Z;
import irvine.math.zi.Zi;
import irvine.oeis.GaussianPrimeIterator;
import irvine.oeis.Sequence1;

/**
 * A239397 Prime Gaussian integers x + y*i sorted by norm and increasing y, with x and y nonnegative.
 * @author Gregory Morse
 */
public class A239397 extends Sequence1 {

  private final GaussianPrimeIterator mPrimes = new GaussianPrimeIterator(GaussianPrimeIterator.Sector.CLOSED_QUADRANT);
  private Z mPending = null;

  @Override
  public Z next() {
    if (mPending != null) {
      final Z value = mPending;
      mPending = null;
      return value;
    }
    final Zi p = mPrimes.next();
    mPending = p.im();
    return p.re();
  }
}
