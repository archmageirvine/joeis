package irvine.oeis;

import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.TreeMap;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.a377.A377091;

/**
 * Statistics of the initial sets of the greedy square-distance sequence.
 * @author Gregory Morse
 */
public class SquareDistancePrefixSequence extends AbstractSequence {

  /** Statistic of the current prefix. */
  protected enum Measure {
    CENTRAL_WORD, LOWER, UPPER, CENTRAL_LENGTH, NONNEGATIVE, NONPOSITIVE, POSITIVE_OUTSIDE, NEGATIVE_OUTSIDE,
    TOTAL_OUTSIDE, LARGEST_GAP, LEAST_MISSING, INTERVAL_INDEX, SQUARE_NEIGHBORS, PAIR_INDEX, LEAST_PAIR, PAIR_COUNT
  }

  private final Measure mMeasure;
  private final Sequence mSource = new A377091();
  // Every integer from mLow through mHigh is known to have appeared.
  private final NavigableSet<Z> mFringe = new TreeSet<>();
  private final NavigableMap<Z, Integer> mGaps = new TreeMap<>();
  private final NavigableSet<Z> mMissingPairs = new TreeSet<>();
  private Z mLow = Z.ZERO;
  private Z mHigh = Z.ZERO;
  private Z mRadius = Z.ZERO;
  private long mNonnegative = 0;
  private long mNonpositive = 0;
  private long mN = -1;
  private Z mCursor;
  private Z mSquareNeighbors = Z.ZERO;
  private boolean mStarted = false;

  /**
   * Construct the required projection.
   * @param offset sequence offset
   * @param measure statistic of the current prefix
   */
  protected SquareDistancePrefixSequence(final int offset, final Measure measure) {
    super(offset);
    mMeasure = measure;
  }

  private void gap(final Z a, final Z b, final int change) {
    if (a != null && b != null) {
      final Z width = b.subtract(a).subtract(1);
      if (width.signum() > 0) {
        final int count = mGaps.getOrDefault(width, 0) + change;
        if (count == 0) {
          mGaps.remove(width);
        } else {
          mGaps.put(width, count);
        }
      }
    }
  }

  private Z squareNeighbors(final Z v) {
    final Z bound = v.subtract(minimum()).max(maximum().subtract(v));
    long count = 0;
    for (Z d = Z.ONE, step = Z.THREE; d.compareTo(bound) <= 0; d = d.add(step), step = step.add(2)) {
      if (seen(v.add(d))) {
        ++count;
      }
      if (seen(v.subtract(d))) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }

  private boolean pairs() {
    return mMeasure == Measure.PAIR_INDEX || mMeasure == Measure.LEAST_PAIR || mMeasure == Measure.PAIR_COUNT;
  }

  private boolean seen(final Z v) {
    return v.compareTo(mLow) >= 0 && v.compareTo(mHigh) <= 0 || mFringe.contains(v);
  }

  private Z minimum() {
    return mFringe.isEmpty() ? mLow : mLow.min(mFringe.first());
  }

  private Z maximum() {
    return mFringe.isEmpty() ? mHigh : mHigh.max(mFringe.last());
  }

  private void advance() {
    ++mN;
    final Z v = mSource.next();
    if (mMeasure == Measure.LARGEST_GAP && mN > 0) {
      final Z lower = mFringe.lower(v);
      final Z higher = mFringe.higher(v);
      final Z a = v.compareTo(mHigh) <= 0 ? lower : lower == null ? mHigh : mHigh.max(lower);
      final Z b = v.compareTo(mLow) >= 0 ? higher : higher == null ? mLow : mLow.min(higher);
      gap(a, b, -1);
      gap(a, v, 1);
      gap(v, b, 1);
    } else if (mMeasure == Measure.SQUARE_NEIGHBORS && mN > 0) {
      mSquareNeighbors = squareNeighbors(v);
    }
    if (mN > 0) {
      mFringe.add(v);
    }
    if (v.signum() >= 0) {
      ++mNonnegative;
    }
    if (v.signum() <= 0) {
      ++mNonpositive;
    }
    for (Z u = mLow.subtract(1); mFringe.remove(u); u = u.subtract(1)) {
      mLow = u;
    }
    for (Z u = mHigh.add(1); mFringe.remove(u); u = u.add(1)) {
      mHigh = u;
    }
    if (pairs()) {
      mMissingPairs.remove(v.abs());
      final Z radius = minimum().negate().min(maximum());
      // Only pairs with both endpoints in the current enclosing interval count.
      while (mRadius.compareTo(radius) < 0) {
        mRadius = mRadius.add(1);
        if (!seen(mRadius) && !seen(mRadius.negate())) {
          mMissingPairs.add(mRadius);
        }
      }
    }
  }

  @Override
  public Z next() {
    if (mMeasure == Measure.LEAST_MISSING && !mStarted) {
      mStarted = true;
      return Z.ZERO;
    }
    if (mMeasure == Measure.CENTRAL_WORD && mCursor != null && mCursor.compareTo(mHigh) <= 0) {
      final Z v = mCursor;
      mCursor = mCursor.add(1);
      return v;
    }
    do {
      advance();
    } while ((pairs() && mMissingPairs.isEmpty())
      || (mMeasure == Measure.INTERVAL_INDEX && !mHigh.subtract(mLow).equals(Z.valueOf(mN))));
    switch (mMeasure) {
      case CENTRAL_WORD:
        mCursor = mLow.add(1);
        return mLow;
      case LOWER:
        return mLow.negate();
      case UPPER:
        return mHigh;
      case CENTRAL_LENGTH:
        return mHigh.subtract(mLow).add(1);
      case NONNEGATIVE:
        return Z.valueOf(mNonnegative);
      case NONPOSITIVE:
        return Z.valueOf(mNonpositive);
      case POSITIVE_OUTSIDE:
        return Z.valueOf(mNonnegative - 1).subtract(mHigh);
      case NEGATIVE_OUTSIDE:
        return Z.valueOf(mNonpositive - 1).add(mLow);
      case TOTAL_OUTSIDE:
        return Z.valueOf(mN).subtract(mHigh).add(mLow);
      case LARGEST_GAP:
        return mGaps.isEmpty() ? Z.ZERO : mGaps.lastKey();
      case LEAST_MISSING:
        return mHigh.compareTo(mLow.negate()) <= 0 ? mHigh.add(1) : mLow.subtract(1);
      case INTERVAL_INDEX:
        return Z.valueOf(mN);
      case SQUARE_NEIGHBORS:
        return mSquareNeighbors;
      case PAIR_INDEX:
        return Z.valueOf(mN);
      case LEAST_PAIR:
        return mMissingPairs.first();
      default:
        return Z.valueOf(mMissingPairs.size());
    }
  }
}
