package irvine.oeis;

import java.util.ArrayList;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;

/**
 * Positive integers selected by a condition on the divisor sum.
 * @author Gregory Morse
 */
public abstract class SigmaFilterSequence extends Sequence1 implements DirectSequence {

  private static final int BLOCK = 1 << 15;
  private final SegmentedMultiplicativeSieve mSieve = SegmentedMultiplicativeSieve.sigma(BLOCK);
  private final ArrayList<Z> mTerms = new ArrayList<>();
  private final long[] mPrimeSums;
  private long mStart = 1;
  private long mN = 0;

  /**
   * Construct the sequence.
   * @param primeSums also compute the sum of distinct prime factors
   */
  protected SigmaFilterSequence(final boolean primeSums) {
    mPrimeSums = primeSums ? new long[BLOCK] : null;
  }

  /**
   * Select the terms to emit.
   * @param k candidate integer
   * @param sigma sum of divisors
   * @param sopf sum of distinct prime factors, or zero when not requested
   * @return true to include k
   */
  protected abstract boolean accept(long k, long sigma, long sopf);

  @Override
  public Z a(final long n) {
    final int index = Math.toIntExact(n - 1);
    while (mTerms.size() <= index) {
      mSieve.sieve(mStart, 1, mPrimeSums);
      for (int j = 0; j < BLOCK; ++j) {
        if (accept(mStart + j, mSieve.value(j), mPrimeSums == null ? 0 : mPrimeSums[j])) {
          mTerms.add(Z.valueOf(mStart + j));
        }
      }
      mStart = Math.addExact(mStart, BLOCK);
    }
    return mTerms.get(index);
  }

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
