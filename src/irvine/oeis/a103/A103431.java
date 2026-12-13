package irvine.oeis.a103;

import irvine.math.z.Z;
import irvine.oeis.GaussianPrimeIterator;
import irvine.oeis.Sequence1;

/**
 * A103431 Subsequence of the Gaussian primes, where only Gaussian primes a+bi with a&gt;0, b&gt;=0 are listed. Ordered by the norm N(a+bi)=a^2+b^2 and the size of the real part, when the norms are equal. a(n) is the real part of the Gaussian prime. Sequence A103432 gives the imaginary parts.
 * @author Gregory Morse
 */
public class A103431 extends Sequence1 {

  private final GaussianPrimeIterator mPrimes = new GaussianPrimeIterator(GaussianPrimeIterator.Sector.OPEN_IMAGINARY_AXIS);

  @Override
  public Z next() {
    return mPrimes.next().re();
  }
}
