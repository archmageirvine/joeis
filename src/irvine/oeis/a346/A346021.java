package irvine.oeis.a346;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A346021 Primes that are the first in a run of exactly 1 emirp.
 * @author Gregory Morse
 */
public class A346021 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final int mLength;
  private Z mP = Z.ONE;
  private Z mStart = Z.ZERO;
  private int mRun = 0;

  /** Construct the sequence. */
  public A346021() {
    this(1);
  }

  /**
   * Choose the exact run length.
   * @param length run length
   */
  protected A346021(final int length) {
    mLength = length;
  }

  private boolean emirp() {
    if (mP.bitLength() < 60) {
      final long p = mP.longValue();
      final long r = Functions.REVERSE.l(10, p);
      return r != p && mPrime.isPrime(r);
    }
    final Z r = Functions.REVERSE.z(10, mP);
    return !r.equals(mP) && mPrime.isPrime(r);
  }

  @Override
  public Z next() {
    while (true) {
      mP = mPrime.nextPrime(mP);
      if (emirp()) {
        if (mRun++ == 0) {
          mStart = mP;
        }
      } else {
        final int length = mRun;
        mRun = 0;
        if (length == mLength) {
          return mStart;
        }
      }
    }
  }
}
