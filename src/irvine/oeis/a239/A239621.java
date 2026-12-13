package irvine.oeis.a239;

import irvine.math.z.Z;
import irvine.math.zi.Zi;
import irvine.oeis.GaussianPrimeIterator;
import irvine.oeis.Sequence1;

/**
 * A239621 Gaussian primes x + i*y, with x = a(2n-1) &gt;= y = a(2n) &gt;= 0, sorted by norm.
 * @author Gregory Morse
 */
public class A239621 extends Sequence1 {

  private final GaussianPrimeIterator mPrimes = new GaussianPrimeIterator(GaussianPrimeIterator.Sector.OCTANT);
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
