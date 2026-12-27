package irvine.oeis.a154;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A154484 a(n+1)-+a(n) = prime, a(1)=0, a(2)=2.
 * @author Gregory Morse
 */
public class A154484 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final boolean mTwin;
  private final Z mFirst;
  private Z mA;
  private int mN = 0;

  protected A154484(final long first, final long second, final boolean twin) {
    mFirst = Z.valueOf(first);
    mA = Z.valueOf(second);
    mTwin = twin;
  }

  /** Construct the sequence. */
  public A154484() {
    this(0, 2, false);
  }

  private boolean prime(final Z n) {
    return n.bitLength() < Long.SIZE ? mPrime.isPrime(n.longValue()) : n.isProbablePrime();
  }

  @Override
  public Z next() {
    if (mN < 2) {
      return mN++ == 0 ? mFirst : mA;
    }
    final Z twice = mA.multiply2();
    for (long gap = 2; ; gap = mPrime.nextPrime(gap)) {
      if (prime(twice.add(gap))) {
        final Z next = mA.add(gap);
        if (mTwin) {
          final Z product = mA.multiply(next);
          if (!prime(product.subtract(1)) || !prime(product.add(1))) {
            continue;
          }
        }
        mA = next;
        return mA;
      }
    }
  }
}
