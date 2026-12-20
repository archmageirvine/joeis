package irvine.oeis.a129;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;
import irvine.oeis.a000.A000984;

/**
 * A129489 Least k&gt;1 such that binomial(2k,k) is not divisible by any of the first n odd primes.
 * @author Georg Fischer
 */
public class A129489 extends Sequence1 {

  private final Sequence mPrimes = new A000040().skip(1);
  private final Sequence mCentral = new A000984().skip(2);
  private Z mModulus = Z.ONE;
  private Z mC = mCentral.next();
  private long mK = 2;

  @Override
  public Z next() {
    mModulus = mModulus.multiply(mPrimes.next());
    while (!mC.gcd(mModulus).isOne()) {
      mC = mCentral.next();
      ++mK;
    }
    return Z.valueOf(mK);
  }
}
