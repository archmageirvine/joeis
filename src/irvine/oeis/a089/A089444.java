package irvine.oeis.a089;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A089444 Smallest 6-tuple of consecutive primes such that a(n)+a(n+1)+a(n+2), n=1...4, are again consecutive primes.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A089444 extends FiniteSequence {

  private static boolean is(final Fast prime, final long[] p, final int width) {
    long sum = 0;
    for (int k = 0; k < width; ++k) {
      sum += p[k];
    }
    if (!prime.isPrime(sum)) {
      return false;
    }
    for (int k = width; k < p.length; ++k) {
      final long next = sum + p[k] - p[k - width];
      if (prime.nextPrime(sum) != next) {
        return false;
      }
      sum = next;
    }
    return true;
  }

  /**
   * Construct the sequence.
   * @param length number of consecutive primes
   * @param width length of each sum
   */
  protected A089444(final int length, final int width) {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    final long[] p = new long[length];
    p[0] = 2;
    for (int k = 1; k < length; ++k) {
      p[k] = prime.nextPrime(p[k - 1]);
    }
    while (!is(prime, p, width)) {
      System.arraycopy(p, 1, p, 0, length - 1);
      p[length - 1] = prime.nextPrime(p[length - 1]);
    }
    for (final long q : p) {
      add(Z.valueOf(q));
    }
  }

  /** Construct the sequence. */
  public A089444() {
    this(6, 3);
  }
}
