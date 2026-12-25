package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.function.IntUnaryOperator;

import irvine.factor.prime.Fast;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Counts practical-number and prime configurations with one summand drawn from an increasing sequence.
 * @author Gregory Morse
 */
public abstract class PracticalPairCountSequence extends AbstractSequence {
  private final Sequence mCandidates;
  private final IntUnaryOperator mMin;
  private final IntUnaryOperator mLimit;
  private final Fast mPrime = new Fast();
  private final BitSet mKnownPractical = new BitSet();
  private final BitSet mPractical = new BitSet();
  private final BitSet mKnownPrime = new BitSet();
  private final BitSet mPrimes = new BitSet();
  private final List<Integer> mTerms = new ArrayList<>();
  private Z mNext;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param candidates increasing sequence of candidate terms
   * @param min inclusive lower bound
   * @param limit exclusive upper bound
   */
  protected PracticalPairCountSequence(final int offset, final Sequence candidates,
                                       final IntUnaryOperator min, final IntUnaryOperator limit) {
    super(offset);
    mCandidates = candidates;
    mMin = min;
    mLimit = limit;
    mN = offset - 1;
    mNext = candidates.next();
  }

  protected boolean isPractical(final int n) {
    if (n < 1) {
      return false;
    }
    if (!mKnownPractical.get(n)) {
      mPractical.set(n, Predicates.PRACTICAL.is(n));
      mKnownPractical.set(n);
    }
    return mPractical.get(n);
  }

  protected boolean isPrime(final int n) {
    if (n < 2) {
      return false;
    }
    if (!mKnownPrime.get(n)) {
      mPrimes.set(n, mPrime.isPrime(n));
      mKnownPrime.set(n);
    }
    return mPrimes.get(n);
  }

  protected abstract boolean accept(int n, int k);

  @Override
  public Z next() {
    final int n = ++mN;
    final int low = mMin.applyAsInt(n);
    final int high = mLimit.applyAsInt(n);
    while (mNext != null && mNext.compareTo(high) < 0) {
      mTerms.add(mNext.intValueExact());
      mNext = mCandidates.next();
    }
    int lo = 0;
    int hi = mTerms.size();
    while (lo < hi) {
      final int mid = (lo + hi) >>> 1;
      if (mTerms.get(mid) < low) {
        lo = mid + 1;
      } else {
        hi = mid;
      }
    }
    long count = 0;
    for (int j = lo; j < mTerms.size() && mTerms.get(j) < high; ++j) {
      if (accept(n, mTerms.get(j))) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
