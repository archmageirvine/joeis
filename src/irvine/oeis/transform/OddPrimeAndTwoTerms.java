package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.function.IntFunction;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Counts sums of an odd prime and one term from each of two ascending sequences.
 * @author Gregory Morse
 */
public class OddPrimeAndTwoTerms extends AbstractSequence {
  private final Fast mPrime = new Fast();
  private final BitSet mOddPrimes = new BitSet();
  private final List<Integer> mLeft = new ArrayList<>();
  private final List<Integer> mRight = new ArrayList<>();
  private final IntFunction<Z> mLeftFunction;
  private final IntFunction<Z> mRightFunction;
  private long mNextPrime = 3;
  private int mN;

  /**
   * Construct the additive representation counter.
   * @param offset first sequence index
   * @param left first summand by rank, beginning with rank zero
   * @param right second summand by rank, beginning with rank zero
   */
  protected OddPrimeAndTwoTerms(final int offset, final IntFunction<Z> left, final IntFunction<Z> right) {
    super(offset);
    mN = offset - 1;
    mLeftFunction = left;
    mRightFunction = right;
  }

  private static void extend(final List<Integer> terms, final IntFunction<Z> source, final int bound) {
    while (true) {
      final Z candidate = source.apply(terms.size());
      if (candidate.compareTo(Z.valueOf(bound)) > 0) {
        return;
      }
      terms.add(candidate.intValueExact());
    }
  }

  @Override
  public Z next() {
    final int n = ++mN;
    while (mNextPrime <= n) {
      mOddPrimes.set((int) mNextPrime);
      mNextPrime = mPrime.nextPrime(mNextPrime);
    }
    extend(mLeft, mLeftFunction, n - 3);
    extend(mRight, mRightFunction, n - 3);
    long count = 0;
    for (final int left : mLeft) {
      final int rem = n - left;
      for (final int right : mRight) {
        final int p = rem - right;
        if (p < 3) {
          break;
        }
        if (mOddPrimes.get(p)) {
          ++count;
        }
      }
    }
    return Z.valueOf(count);
  }
}
