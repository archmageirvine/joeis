package irvine.oeis.a268;

import java.util.BitSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A268630 a(n)^2 + a(n+1) is prime; lexicographically earliest sequence of nonnegative integers with this property and containing no duplicates.
 * @author Gregory Morse
 */
public class A268630 extends Sequence0 {

  private final BitSet mUsed = new BitSet();
  private final Fast mPrime = new Fast();
  private int mLast = 0;

  @Override
  public Z next() {
    if (!mUsed.get(0)) {
      mUsed.set(0);
      return Z.ZERO;
    }
    final long square = (long) mLast * mLast;
    int k = mUsed.nextClearBit(1);
    while (!mPrime.isPrime(square + k)) {
      k = mUsed.nextClearBit(k + 1);
    }
    mUsed.set(k);
    mLast = k;
    return Z.valueOf(k);
  }
}
