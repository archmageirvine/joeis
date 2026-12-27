package irvine.oeis.a308;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.LongUtils;
import irvine.math.z.Fibonacci;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A308795 Primes p such that A001177(p) = (p-1)/2.
 * @author Gregory Morse
 */
public class A308795 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final int mDivisor;
  private long mP = 1;

  protected A308795(final int divisor) {
    mDivisor = divisor;
  }

  /** Construct the sequence. */
  public A308795() {
    this(2);
  }

  // Fast doubling for the small moduli in the prime search.
  private boolean isZero(final long n) {
    if (mP > LongUtils.MODLIMIT / 2) {
      return Fibonacci.fibonacci(n, mP) == 0;
    }
    long a = 0;
    long b = 1;
    for (long bit = Long.highestOneBit(n); bit != 0; bit >>>= 1) {
      final long c = a * (2 * b + mP - a) % mP;
      final long d = (a * a + b * b) % mP;
      if ((n & bit) == 0) {
        a = c;
        b = d;
      } else {
        a = d;
        b = (c + d) % mP;
      }
    }
    return a == 0;
  }

  private boolean isFirst(final long n) {
    if (!isZero(n)) {
      return false;
    }
    // The rank of apparition divides every index giving a zero.
    for (final Z q : Jaguar.factor(n).toZArray()) {
      if (isZero(n / q.longValueExact())) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    do {
      mP = mPrime.nextPrime(mP);
    } while ((mP - 1) % mDivisor != 0 || !isFirst((mP - 1) / mDivisor));
    return Z.valueOf(mP);
  }
}
