package irvine.oeis.a062;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A062391 a(1) = 3, a(2) = 5; a(n+1) = smallest prime number &gt; a(n) such that the sum of any three consecutive terms is a prime.
 * @author Sean A. Irvine
 */
public class A062391 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private Z mA;
  private Z mB;
  private int mN = 0;

  protected A062391(final long first, final long second) {
    mA = Z.valueOf(first);
    mB = Z.valueOf(second);
  }

  /** Construct the sequence. */
  public A062391() {
    this(3, 5);
  }

  @Override
  public Z next() {
    if (mN < 2) {
      return mN++ == 0 ? mA : mB;
    }
    Z p = mB;
    final Z t = mA.add(mB);
    while (true) {
      p = mPrime.nextPrime(p);
      if (t.add(p).isProbablePrime()) {
        mA = mB;
        mB = p;
        return p;
      }
    }
  }
}
