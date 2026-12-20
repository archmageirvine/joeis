package irvine.oeis.a371;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A371821 Composite numbers which divide the concatenation of their ascending ordered prime factors, with repetition, when written in binary.
 * @author Georg Fischer
 */
public class A371821 extends CachedSequence {

  private final Fast mPrime = new Fast();
  private final TreeSet<Long> mPending = new TreeSet<>();
  private final boolean mReverse;
  private long mLimit = 1;

  /**
   * Construct the sequence.
   * @param reverse reverse the bits of each prime separately
   */
  protected A371821(final boolean reverse) {
    super(1);
    mReverse = reverse;
  }

  /** Construct the sequence. */
  public A371821() {
    this(false);
  }

  private long digits(final long p) {
    return mReverse ? Long.reverse(p) >>> Long.numberOfLeadingZeros(p) : p;
  }

  private void search(final long product, final Z prefix, final long least, final long lower) {
    final long bound = mLimit / product;
    // Extend the nondecreasing prefix while at least two factors still fit.
    for (long p = least; p <= bound / p; p = mPrime.nextPrime(p)) {
      search(product * p, prefix.shiftLeft(Long.SIZE - Long.numberOfLeadingZeros(p)).add(digits(p)), p, lower);
    }
    if (product > 1) {
      // Without bit reversal the last (odd) prime must divide the prefix.
      final int bits = prefix.bitLength();
      final long c = prefix.longValue();
      final long last = !mReverse && bits < Long.SIZE ? Math.min(c, bound) : bound;
      final long start = Math.max(least - 1, lower / product);
      if (start >= last) {
        return;
      }
      for (long p = mPrime.nextPrime(start); p <= last; p = mPrime.nextPrime(p)) {
        if (mReverse || bits >= Long.SIZE || c % p == 0) {
          final int shift = Long.SIZE - Long.numberOfLeadingZeros(p);
          final long n = product * p;
          if (bits + shift < Long.SIZE
            ? ((c << shift) | digits(p)) % n == 0
            : prefix.shiftLeft(shift).add(digits(p)).mod(n) == 0) {
            mPending.add(n);
          }
        }
      }
    }
  }

  @Override
  protected Z compute(final Z n) {
    if (n.signum() <= 0) {
      throw new IllegalArgumentException();
    }
    if (n.compareTo(Z.ONE) > 0) {
      a(n.subtract(1));
    }
    while (mPending.isEmpty()) {
      final long lower = mLimit;
      mLimit = Math.multiplyExact(2, lower);
      // Even composites cannot work: the concatenation ends in 1,
      // except for unreversed powers of two, where it ends in 10.
      search(1, Z.ZERO, 3, lower);
    }
    return Z.valueOf(mPending.pollFirst());
  }
}
