package irvine.oeis.a249;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A249800 a(n) is the smallest prime q such that n(q+1)+1 is prime, that is, the smallest prime q such that n = (p-1)/(q+1) with p prime; or a(n) = -1 if no such q exists.
 * @author Gregory Morse
 */
public class A249800 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final int mSign;
  private final boolean mReturnP;
  private Z mN = Z.ZERO;

  protected A249800(final int sign, final boolean returnP) {
    mSign = sign;
    mReturnP = returnP;
  }

  /** Construct the sequence. */
  public A249800() {
    this(1, false);
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    Z q = Z.ONE;
    // Existence for every n is conjectural. A search cutoff would not prove the -1 case.
    while (true) {
      q = mPrime.nextPrime(q);
      final Z p = mN.multiply(q.add(mSign)).add(mSign);
      if (mPrime.isPrime(p)) {
        return mReturnP ? p : q;
      }
    }
  }
}
