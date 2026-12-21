package irvine.oeis.a248;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicLongArray;

/**
 * A248035 Least positive integer m such that m + n divides phi(m)^2 + phi(n)^2, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A248035 extends Sequence1 {

  protected static final int BLOCK = 1 << 16;
  private final SegmentedMultiplicativeSieve mSieve;
  private final LongDynamicLongArray mValues = new LongDynamicLongArray();
  private long mN = 0;

  /**
   * Construct the search for a multiplicative function.
   * @param sieve sieve for a block of function values
   */
  protected A248035(final SegmentedMultiplicativeSieve sieve) {
    mSieve = sieve;
  }

  /** Construct the sequence. */
  public A248035() {
    this(SegmentedMultiplicativeSieve.phi(BLOCK));
  }

  private long value(final long k) {
    while (mValues.length() < k) {
      final long start = mValues.length();
      mSieve.sieve(start + 1, 1);
      for (int j = 0; j < BLOCK; ++j) {
        mValues.set(start + j, mSieve.value(j));
      }
    }
    return mValues.get(k - 1);
  }

  protected boolean accept(final long x, final long y, final long modulus) {
    if (x <= Integer.MAX_VALUE && y <= Integer.MAX_VALUE) {
      return (x * x + y * y) % modulus == 0;
    }
    return Z.valueOf(x).square().add(Z.valueOf(y).square()).mod(modulus) == 0;
  }

  @Override
  public Z next() {
    final long y = value(++mN);
    long m = 1;
    while (!accept(value(m), y, Math.addExact(m, mN))) {
      ++m;
    }
    return Z.valueOf(m);
  }
}
