package irvine.oeis;

import irvine.math.z.Z;
import irvine.math.zi.Zi;

/**
 * Count Gaussian primes in circular sectors with increasing integer radius.
 * @author Gregory Morse
 */
public class GaussianPrimeCensus extends AbstractSequence {

  private final GaussianPrimeIterator mPrimes;
  private final boolean mStrict;
  private final boolean mAnnulus;
  private Zi mPrime;
  private long mRadius;
  private Z mCount = Z.ZERO;

  /**
   * Construct the census.
   * @param offset first sequence index
   * @param sector angle and boundary for enumeration
   * @param strict exclude the axes
   * @param annulus count only primes outside the circle of radius n
   */
  public GaussianPrimeCensus(final int offset, final GaussianPrimeIterator.Sector sector, final boolean strict, final boolean annulus) {
    super(offset);
    mPrimes = new GaussianPrimeIterator(sector);
    mPrime = mPrimes.next();
    mRadius = annulus ? offset : offset - 1;
    mStrict = strict;
    mAnnulus = annulus;
  }

  @Override
  public Z next() {
    final Z previous = mCount;
    final Z limit = Z.valueOf(++mRadius).square();
    while (mPrime.abs().compareTo(limit) <= 0) {
      if (!mStrict || !mPrime.re().isZero() && !mPrime.im().isZero()) {
        mCount = mCount.add(1);
      }
      mPrime = mPrimes.next();
    }
    return mAnnulus ? mCount.subtract(previous) : mCount;
  }
}
