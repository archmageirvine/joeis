package irvine.oeis;

import irvine.math.z.Z;
import irvine.util.array.LongDynamicBooleanArray;

/**
 * Statistics of the wrecker ball walk of A228474.
 * @author Gregory Morse
 */
public class WreckerBall extends Sequence0 {

  /** Walk statistic or condition on starting positions. */
  protected enum Mode {
    /** Right moves. */
    RIGHT,
    /** Left moves. */
    LEFT,
    /** Left minus right moves. */
    BALANCE,
    /** Moves away from zero. */
    AWAY,
    /** Minimum distance before an outward move. */
    NEAREST_AWAY,
    /** Negative positions. */
    NEGATIVE,
    /** Positive positions. */
    POSITIVE,
    /** Largest negative position. */
    MAX_NEGATIVE,
    /** Smallest positive position. */
    MIN_POSITIVE,
    /** Maximum distance. */
    FARTHEST,
    /** Sign at maximum distance. */
    FARTHEST_SIGN,
    /** Length of the interval visited. */
    SPAN,
    /** Steps to a previously visited position. */
    REVISITS,
    /** Smallest positive origin of a revisit. */
    MIN_POSITIVE_REPEAT,
    /** Largest negative origin of a revisit. */
    MAX_NEGATIVE_REPEAT,
    /** Smallest distance before a revisit. */
    NEAREST_REPEAT,
    /** Smallest negative origin of a revisit. */
    MIN_NEGATIVE_REPEAT,
    /** Largest positive origin of a revisit. */
    MAX_POSITIVE_REPEAT,
    /** Largest distance before a revisit. */
    FARTHEST_REPEAT,
    /** Sign at minimum nonzero distance. */
    NEAREST_SIGN,
    /** Sign at minimum distance before an outward move. */
    NEAREST_AWAY_SIGN,
    /** Revisits from negative positions. */
    NEGATIVE_REPEAT,
    /** Revisits from positive positions. */
    POSITIVE_REPEAT,
    /** Revisits from positive minus negative positions. */
    REPEAT_BALANCE,
    /** Outward moves from negative positions. */
    NEGATIVE_AWAY,
    /** Outward moves from positive positions. */
    POSITIVE_AWAY,
    /** Outward moves from positive minus negative positions. */
    AWAY_BALANCE,
    /** Starting positions without revisits. */
    NO_REPEAT,
    /** Starting positions without positive outward moves. */
    NO_POSITIVE_AWAY,
    /** Starting positions with outward moves only at negative positions. */
    ONLY_NEGATIVE_AWAY
  }

  private static final class Visits {
    private long mPositive;
    private long mNegative;
    private long mNearPositive;
    private long mNearNegative;
    private long mFarPositive;
    private long mFarNegative;

    private void record(final long x) {
      if (x > 0) {
        ++mPositive;
        mNearPositive = mNearPositive == 0 ? x : Math.min(mNearPositive, x);
        mFarPositive = Math.max(mFarPositive, x);
      } else {
        ++mNegative;
        mNearNegative = mNearNegative == 0 ? -x : Math.min(mNearNegative, -x);
        mFarNegative = Math.max(mFarNegative, -x);
      }
    }

    private long total() {
      return mPositive + mNegative;
    }

    private long near() {
      return mNearNegative == 0 || mNearPositive == 0 ? mNearNegative + mNearPositive : Math.min(mNearNegative, mNearPositive);
    }

    private long far() {
      return Math.max(mFarNegative, mFarPositive);
    }

    private long nearSign() {
      return mNearPositive == 0 || mNearNegative == 0 ? Long.compare(mNearPositive, mNearNegative) : Long.compare(mNearNegative, mNearPositive);
    }
  }

  private final Mode mMode;
  private long mN = -1;

  /**
   * Construct the sequence.
   * @param mode statistic or selection rule
   */
  protected WreckerBall(final Mode mode) {
    mMode = mode;
  }

  private static long index(final long x) {
    return x >= 0 ? 2 * x : 1 - 2 * x;
  }

  private long walk(final long start) {
    final LongDynamicBooleanArray seen = new LongDynamicBooleanArray();
    final Visits all = new Visits();
    final Visits away = new Visits();
    final Visits repeat = new Visits();
    long left = 0;
    long right = 0;
    long x = start;
    for (long k = 1; x != 0; ++k) {
      all.record(x);
      seen.set(index(x));
      long step = x > 0 ? -k : k;
      if (seen.isSet(index(x + step))) {
        if (x > 0 && (mMode == Mode.NO_POSITIVE_AWAY || mMode == Mode.ONLY_NEGATIVE_AWAY)) {
          return -1;
        }
        away.record(x);
        step = -step;
        // The alternative destination can also have been visited.
        if (seen.isSet(index(x + step))) {
          if (mMode == Mode.NO_REPEAT) {
            return -1;
          }
          repeat.record(x);
        }
      }
      if (step > 0) {
        ++right;
      } else {
        ++left;
      }
      x += step;
    }
    switch (mMode) {
      case RIGHT:
        return right;
      case LEFT:
        return left;
      case BALANCE:
        return left - right;
      case AWAY:
        return away.total();
      case NEAREST_AWAY:
        return away.near();
      case NEGATIVE:
        return all.mNegative;
      case POSITIVE:
        return all.mPositive;
      case MAX_NEGATIVE:
        return -all.mNearNegative;
      case MIN_POSITIVE:
        return all.mNearPositive;
      case FARTHEST:
        return all.far();
      case FARTHEST_SIGN:
        return Long.compare(all.mFarPositive, all.mFarNegative);
      case SPAN:
        return all.mFarPositive + all.mFarNegative;
      case REVISITS:
        return repeat.total();
      case MIN_POSITIVE_REPEAT:
        return repeat.mNearPositive;
      case MAX_NEGATIVE_REPEAT:
        return -repeat.mNearNegative;
      case NEAREST_REPEAT:
        return repeat.near();
      case MIN_NEGATIVE_REPEAT:
        return -repeat.mFarNegative;
      case MAX_POSITIVE_REPEAT:
        return repeat.mFarPositive;
      case FARTHEST_REPEAT:
        return repeat.far();
      case NEAREST_SIGN:
        return all.nearSign();
      case NEAREST_AWAY_SIGN:
        return away.nearSign();
      case NEGATIVE_REPEAT:
        return repeat.mNegative;
      case POSITIVE_REPEAT:
        return repeat.mPositive;
      case REPEAT_BALANCE:
        return repeat.mPositive - repeat.mNegative;
      case NEGATIVE_AWAY:
        return away.mNegative;
      case POSITIVE_AWAY:
        return away.mPositive;
      case AWAY_BALANCE:
        return away.mPositive - away.mNegative;
      case ONLY_NEGATIVE_AWAY:
        return away.total() == 0 ? -1 : start;
      default:
        return start;
    }
  }

  @Override
  public Z next() {
    long value;
    do {
      value = walk(++mN);
    } while (value < 0 && (mMode == Mode.NO_REPEAT || mMode == Mode.NO_POSITIVE_AWAY || mMode == Mode.ONLY_NEGATIVE_AWAY));
    return Z.valueOf(value);
  }
}
