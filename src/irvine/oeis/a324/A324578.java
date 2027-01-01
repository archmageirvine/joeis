package irvine.oeis.a324;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A324578 Numbers n for which n*A276086(n) is a term of A055932.
 * @author Gregory Morse
 */
public class A324578 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final boolean mOrdered;
  private long mN = 0;

  protected A324578(final boolean ordered) {
    mOrdered = ordered;
  }

  /** Construct the sequence. */
  public A324578() {
    this(false);
  }

  private boolean accepts(final long n) {
    final int twos = Long.numberOfTrailingZeros(n);
    long digits = n / 2;
    long rest = n >>> twos;
    long prev = twos + (n & 1);
    for (long p = 3; digits != 0 || rest != 1; p = p == 3 ? 5 : mPrime.nextPrime(p)) {
      long e = digits % p;
      digits /= p;
      while (rest % p == 0) {
        rest /= p;
        ++e;
      }
      if (e == 0 || (mOrdered && e > prev)) {
        return false;
      }
      prev = e;
    }
    return true;
  }

  @Override
  public Z next() {
    while (!accepts(++mN)) {
      // Continue.
    }
    return Z.valueOf(mN);
  }
}
