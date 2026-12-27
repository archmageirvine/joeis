package irvine.oeis.a103;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A103548 a(n) is the largest n-digit zeroless prime such that the sum of the two numbers that result from splitting a(n) between any two of its digits is a distinct prime.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A103548 extends FiniteSequence {

  private final Fast mPrime = new Fast();

  private boolean valid(final long p) {
    if (!mPrime.isPrime(p)) {
      return false;
    }
    for (long d = 10; d < p; d *= 10) {
      final long sum = p / d + p % d;
      if (!mPrime.isPrime(sum)) {
        return false;
      }
      for (long e = 10; e < d; e *= 10) {
        if (p / e + p % e == sum) {
          return false;
        }
      }
    }
    return true;
  }

  private long largest(final long prefix, final int left) {
    if (left == 1) {
      for (final int d : new int[] {9, 7, 3, 1}) {
        final long p = 10 * prefix + d;
        if (valid(p)) {
          return p;
        }
      }
    } else {
      // The suffix is odd at every split, so each prefix must be even.
      for (int d = 8; d >= 2; d -= 2) {
        final long p = largest(10 * prefix + d, left - 1);
        if (p != 0) {
          return p;
        }
      }
    }
    return 0;
  }

  /** Construct the sequence. */
  public A103548() {
    super(2, FINITE, new Z[0]);
    long p;
    for (int n = 2; (p = largest(0, n)) != 0; ++n) {
      add(Z.valueOf(p));
    }
  }
}
