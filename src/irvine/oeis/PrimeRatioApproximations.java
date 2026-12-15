package irvine.oeis;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.TreeMap;

import irvine.factor.prime.Fast;
import irvine.math.cr.CR;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Successively closer approximations by ratios of two primes.
 * @author Gregory Morse
 */
public class PrimeRatioApproximations extends Sequence1 {

  /** Which approximations to consider. */
  public enum Side {
    /** Strictly below the target. */
    LOWER,
    /** Strictly above the target. */
    UPPER,
    /** Either side, larger ratio first on a tie. */
    BOTH
  }

  private final Fast mPrime = new Fast();
  private final CR mReal;
  private final Q mRational;
  private final Side mSide;
  private final boolean mNumerator;
  private final Deque<Z> mPending = new ArrayDeque<>();
  private final Map<Z, Q> mCandidates = new TreeMap<>();
  private Z mLimit = Z.ONE;
  private Q mBest;

  private PrimeRatioApproximations(final CR real, final Q rational, final Side side, final boolean numerator) {
    mReal = real;
    mRational = rational;
    mSide = side;
    mNumerator = numerator;
  }

  /**
   * Construct the sequence.
   * @param target positive irrational to approximate
   * @param side side of approximation
   * @param numerator true for numerators, false for denominators
   */
  protected PrimeRatioApproximations(final CR target, final Side side, final boolean numerator) {
    this(target, null, side, numerator);
  }

  /**
   * Construct the sequence.
   * @param target positive rational to approximate
   * @param side side of approximation
   * @param numerator true for numerators, false for denominators
   */
  protected PrimeRatioApproximations(final Q target, final Side side, final boolean numerator) {
    this(null, target, side, numerator);
  }

  private int compare(final Q value) {
    return mRational == null ? CR.valueOf(value).compareTo(mReal) : value.compareTo(mRational);
  }

  private boolean improves(final Q value) {
    // The midpoint decides which of two distinct ratios is closer.
    return mBest == null || value.compareTo(mBest) * compare(value.add(mBest).divide(2)) < 0;
  }

  private void consider(final Q value, final Z denominator) {
    final int cmp = compare(value);
    if ((cmp < 0 && mSide != Side.UPPER || cmp > 0 && mSide != Side.LOWER) && improves(value)) {
      mCandidates.merge(denominator, value, (x, y) -> {
        final int sign = compare(x.add(y).divide(2));
        return (sign <= 0) == (x.compareTo(y) > 0) ? x : y;
      });
    }
  }

  // Stern-Brocot intervals: the mediant has least denominator in the
  // open interval. Prune the side farther from the target once it
  // cannot improve the record from the preceding denominator range.
  private void search(final Q lo, final Q hi) {
    final Deque<Q> stack = new ArrayDeque<>();
    stack.push(hi);
    stack.push(lo);
    while (!stack.isEmpty()) {
      final Q left = stack.pop();
      final Q right = stack.pop();
      final Z den = left.den().add(right.den());
      if (den.compareTo(mLimit) <= 0) {
        final Q mid = new Q(left.num().add(right.num()), den);
        final int cmp = compare(mid);
        final boolean better = improves(mid);
        if (better && den.shiftLeft(1).compareTo(mLimit) > 0 && mPrime.isPrime(den) && mPrime.isPrime(mid.num())) {
          consider(mid, den);
        }
        if (cmp > 0 || (better && mSide != Side.UPPER)) {
          stack.push(mid);
          stack.push(left);
        }
        if (cmp < 0 || (better && mSide != Side.LOWER)) {
          stack.push(right);
          stack.push(mid);
        }
      }
    }
  }

  @Override
  public Z next() {
    while (mPending.isEmpty()) {
      mLimit = mLimit.shiftLeft(1);
      if (mLimit.equals(Z.TWO)) {
        // Equal prime pairs reduce to 1; only 2/2 can be a record.
        consider(Q.ONE, Z.TWO);
      }
      // Initially it suffices to search up to 2*x+1 by Bertrand's postulate.
      Q left = Q.ZERO;
      do {
        final Q right = left.add(Q.ONE);
        // Skip entire unit intervals outside the current record.
        if ((compare(right) > 0 || (mSide != Side.UPPER && improves(right)))
          && (compare(left) < 0 || (mSide != Side.LOWER && improves(left)))) {
          search(left, right);
        }
        left = right;
      } while (compare(left) < 0 || (mSide != Side.LOWER && (mBest == null ? compare(left.subtract(Q.ONE).divide(2)) <= 0 : improves(left))));
      for (final Map.Entry<Z, Q> e : mCandidates.entrySet()) {
        final Q value = e.getValue();
        if (improves(value)) {
          mBest = value;
          final Z den = e.getKey();
          final Z num = value.multiply(den).toZ();
          mPending.add(mNumerator ? num : den);
          if (mSide == Side.BOTH && mRational != null) {
            final Q other = mRational.multiply(den).multiply(2).subtract(new Q(num));
            if (other.isInteger() && other.num().signum() > 0 && other.num().compareTo(num) < 0 && mPrime.isPrime(other.num())) {
              mPending.add(mNumerator ? other.num() : den);
            }
          }
        }
      }
      mCandidates.clear();
    }
    return mPending.remove();
  }
}
