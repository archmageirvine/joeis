package irvine.oeis.a106;

import irvine.math.z.Z;
import irvine.math.zi.Zi;
import irvine.oeis.GaussianPrimeIterator;
import irvine.oeis.Sequence1;

/**
 * Select Gaussian primes that divide the sum through that prime.
 * @author Gregory Morse
 */
class GaussianPrimeSumDivisor extends Sequence1 {

  private final GaussianPrimeIterator mPrimes = new GaussianPrimeIterator(GaussianPrimeIterator.Sector.OPEN_IMAGINARY_AXIS);
  private final boolean mImaginary;
  private Zi mSum = Zi.ZERO;

  GaussianPrimeSumDivisor(final boolean imaginary) {
    mImaginary = imaginary;
  }

  @Override
  public Z next() {
    while (true) {
      final Zi p = mPrimes.next();
      mSum = mSum.add(p);
      final Zi product = mSum.multiply(p.conjugate());
      final Z norm = p.abs();
      if (product.re().mod(norm).isZero() && product.im().mod(norm).isZero()) {
        return mImaginary ? p.im() : p.re();
      }
    }
  }
}
