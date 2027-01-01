package irvine.oeis.a098;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A098038 Numbers p such that p = (prime(n)+ prime(n+2))/2 is prime for prime indices n=2, 3, 5...
 * @author Gregory Morse
 */
public class A098038 extends Sequence2 {

  private final Fast mPrime = new Fast();
  private final long mGap;
  private long mN = 1;

  /**
   * Construct the sequence.
   * @param gap difference between the two prime indices
   */
  protected A098038(final long gap) {
    mGap = gap;
  }

  /** Construct the sequence. */
  public A098038() {
    this(2);
  }

  @Override
  public Z next() {
    while (true) {
      mN = mPrime.nextPrime(mN);
      final Z p = Functions.PRIME.z(mN).add(Functions.PRIME.z(mN + mGap)).divide2();
      if (p.isProbablePrime()) {
        return p;
      }
    }
  }
}
