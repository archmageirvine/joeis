package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.IntUnaryOperator;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Counts a prime plus two independently indexed nonnegative summands.
 * @author Gregory Morse
 */
public class PrimeAndTwoSummands extends AbstractSequence {
  private final Fast mPrime = new Fast();
  private final BitSet mPrimes = new BitSet();
  private final BitSet mTested = new BitSet();
  private final BitSet mAccepted = new BitSet();
  private final List<Integer> mLeft = new ArrayList<>();
  private final List<Integer> mRight = new ArrayList<>();
  private final IntUnaryOperator mTarget;
  private final IntFunction<Z> mLeftFunction;
  private final IntFunction<Z> mRightFunction;
  private final IntUnaryOperator mWeight;
  private final IntPredicate mAdmissible;
  private final int mScale;
  private final boolean mOrdered;
  private final IntPredicate mPrimeFilter;
  private int mN;
  private long mNextPrime;

  /**
   * Construct the additive representation counter.
   * @param offset first sequence index
   * @param target integer to represent
   * @param left first ascending sequence, indexed from zero
   * @param right second ascending sequence, indexed from zero
   * @param weight positive multiplier on the second summand
   * @param scale positive multiplier on the sum of the two terms
   * @param oddPrime exclude the prime 2
   * @param admissible restriction on the sum before scaling
   */
  protected PrimeAndTwoSummands(final int offset, final IntUnaryOperator target, final IntFunction<Z> left,
                               final IntFunction<Z> right, final IntUnaryOperator weight, final int scale,
                               final boolean oddPrime, final IntPredicate admissible) {
    this(offset, target, left, right, weight, scale, oddPrime, admissible, false, null);
  }

  /**
   * Construct a counter with optional restrictions on ranks and primes.
   * @param offset first sequence index
   * @param target integer to represent
   * @param left first ascending sequence, indexed from zero
   * @param right second ascending sequence, indexed from zero
   * @param weight positive multiplier on the second summand
   * @param scale positive multiplier on the sum of the two terms
   * @param oddPrime exclude the prime 2
   * @param admissible restriction on the sum before scaling
   * @param ordered require first summand rank not to exceed second summand rank
   * @param primeFilter additional restriction on the prime
   */
  protected PrimeAndTwoSummands(final int offset, final IntUnaryOperator target, final IntFunction<Z> left,
                               final IntFunction<Z> right, final IntUnaryOperator weight, final int scale,
                               final boolean oddPrime, final IntPredicate admissible, final boolean ordered,
                               final IntPredicate primeFilter) {
    super(offset);
    mN = offset - 1;
    mTarget = target;
    mLeftFunction = left;
    mRightFunction = right;
    mWeight = weight;
    mScale = scale;
    mAdmissible = admissible;
    mOrdered = ordered;
    mPrimeFilter = primeFilter;
    mNextPrime = oddPrime ? 3 : 2;
  }

  private static void extend(final List<Integer> terms, final IntFunction<Z> source, final int bound) {
    final Z max = Z.valueOf(bound);
    while (true) {
      final Z candidate = source.apply(terms.size());
      if (candidate == null || candidate.compareTo(max) > 0) {
        return;
      }
      terms.add(candidate.intValueExact());
    }
  }

  private boolean admissible(final int sum) {
    if (mAdmissible == null) {
      return true;
    }
    if (!mTested.get(sum)) {
      mAccepted.set(sum, mAdmissible.test(sum));
      mTested.set(sum);
    }
    return mAccepted.get(sum);
  }

  @Override
  public Z next() {
    final int target = mTarget.applyAsInt(++mN);
    while (mNextPrime <= target) {
      if (mPrimeFilter == null || mPrimeFilter.test((int) mNextPrime)) {
        mPrimes.set((int) mNextPrime);
      }
      mNextPrime = mPrime.nextPrime(mNextPrime);
    }
    final int weight = mWeight.applyAsInt(mN);
    final int max = (target - 2) / mScale;
    extend(mLeft, mLeftFunction, max);
    extend(mRight, mRightFunction, max / weight);
    long count = 0;
    for (int i = 0; i < mLeft.size(); ++i) {
      final int left = mLeft.get(i);
      for (int j = mOrdered ? i : 0; j < mRight.size(); ++j) {
        final long sum = left + (long) weight * mRight.get(j);
        if (sum > max) {
          break;
        }
        final int p = target - mScale * (int) sum;
        if (p >= 2 && mPrimes.get(p) && admissible((int) sum)) {
          ++count;
        }
      }
    }
    return Z.valueOf(count);
  }
}
