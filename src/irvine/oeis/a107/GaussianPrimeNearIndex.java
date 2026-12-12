package irvine.oeis.a107;

import irvine.math.z.Z;
import irvine.oeis.GaussianPrimeIterator;
import irvine.oeis.Sequence1;

/**
 * Find Gaussian-prime indices within one half of a multiple of the modulus.
 * @author Gregory Morse
 */
class GaussianPrimeNearIndex extends Sequence1 {

  private final GaussianPrimeIterator mPrimes = new GaussianPrimeIterator(GaussianPrimeIterator.Sector.OPEN_IMAGINARY_AXIS);
  private final boolean mNorm;
  private Z mIndex = Z.ZERO;

  GaussianPrimeNearIndex(final boolean norm) {
    mNorm = norm;
  }

  @Override
  public Z next() {
    while (true) {
      mIndex = mIndex.add(1);
      final Z norm = mPrimes.next().abs();
      final Z m = mIndex.square().divide(norm).sqrt();
      final Z low = mIndex.multiply2().subtract(1).square();
      final Z high = mIndex.multiply2().add(1).square();
      final Z multiple = norm.multiply(m.square()).shiftLeft(2);
      final Z next = norm.multiply(m.add(1).square()).shiftLeft(2);
      if (multiple.compareTo(low) > 0 && multiple.compareTo(high) < 0
        || next.compareTo(low) > 0 && next.compareTo(high) < 0) {
        return mNorm ? norm : mIndex;
      }
    }
  }
}
