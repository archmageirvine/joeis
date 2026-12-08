package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a377.A377091;

/**
 * Statistics of sign blocks and unit-step runs in the greedy square-distance sequence.
 * @author Gregory Morse
 */
public class SquareDistanceRunSequence extends Sequence1 {

  private enum Field {
    NONE, LENGTH, FIRST_INDEX, LAST_INDEX, FIRST_ABS, LAST_ABS
  }

  /** Statistic of the completed block. */
  protected enum Measure {
    POSITIVE_LENGTH(1, Field.LENGTH), NEGATIVE_LENGTH(-1, Field.LENGTH),
    POSITIVE_FIRST_INDEX(1, Field.FIRST_INDEX), POSITIVE_LAST_INDEX(1, Field.LAST_INDEX),
    POSITIVE_FIRST_VALUE(1, Field.FIRST_ABS), POSITIVE_LAST_VALUE(1, Field.LAST_ABS),
    NEGATIVE_FIRST_VALUE(-1, Field.FIRST_ABS), NEGATIVE_LAST_VALUE(-1, Field.LAST_ABS),
    NEGATIVE_LAST_INDEX(-1, Field.LAST_INDEX),
    UNIT_LENGTH, ABS_UP, ABS_DOWN, UNIT, SORTED_UNIT, SPAN,
    ABS_UP_INDEX, ABS_DOWN_INDEX, UNIT_INDEX, CROSS_INDEX, CROSS_END, CROSS_START;

    private final int mSign;
    private final Field mField;

    Measure(final int sign, final Field field) {
      mSign = sign;
      mField = field;
    }

    Measure() {
      this(0, Field.NONE);
    }
  }

  private final Measure mMeasure;
  private final boolean mDirection;
  private final boolean mExtent;
  private final Sequence mSource = new A377091();
  private Z mFollowing = mSource.next();
  private long mIndex = 0;

  /**
   * Construct the required block sequence.
   * @param measure statistic of each block
   */
  protected SquareDistanceRunSequence(final Measure measure) {
    mMeasure = measure;
    mDirection = measure == Measure.ABS_UP || measure == Measure.ABS_DOWN || measure == Measure.UNIT
      || measure == Measure.ABS_UP_INDEX || measure == Measure.ABS_DOWN_INDEX || measure == Measure.UNIT_INDEX;
    mExtent = measure == Measure.SPAN || measure == Measure.SORTED_UNIT;
  }

  private static Z select(final Field field, final long start, final long end, final Z first, final Z last) {
    switch (field) {
      case LENGTH:
        return Z.valueOf(end - start + 1);
      case FIRST_INDEX:
        return Z.valueOf(start);
      case LAST_INDEX:
        return Z.valueOf(end);
      case FIRST_ABS:
        return first.abs();
      default:
        return last.abs();
    }
  }

  @Override
  public Z next() {
    while (true) {
      final long start = mIndex;
      final Z first = mFollowing;
      final int sign = first.signum();
      Z last = first;
      Z min = first;
      Z max = first;
      boolean up = true;
      boolean down = true;
      mFollowing = mSource.next();
      ++mIndex;
      while (mMeasure == Measure.UNIT_LENGTH ? mFollowing.subtract(last).abs().isOne() : mFollowing.signum() == sign) {
        if (mDirection) {
          final Z step = mFollowing.abs().subtract(last.abs());
          up &= step.isOne();
          down &= step.equals(Z.NEG_ONE);
        }
        last = mFollowing;
        if (mExtent) {
          min = min.min(last);
          max = max.max(last);
        }
        mFollowing = mSource.next();
        ++mIndex;
      }
      final long length = mIndex - start;
      if (mMeasure.mField != Field.NONE) {
        if (sign == mMeasure.mSign) {
          return select(mMeasure.mField, start, mIndex - 1, first, last);
        }
        continue;
      }
      switch (mMeasure) {
        case UNIT_LENGTH:
          return Z.valueOf(length);
        case ABS_UP:
          return up ? Z.ONE : Z.ZERO;
        case ABS_DOWN:
          return down ? Z.ONE : Z.ZERO;
        case UNIT:
          return up || down ? Z.ONE : Z.ZERO;
        case SORTED_UNIT:
          return max.subtract(min).equals(Z.valueOf(length - 1)) ? Z.ONE : Z.ZERO;
        case SPAN:
          return max.subtract(min);
        case ABS_UP_INDEX:
          if (up) {
            return Z.valueOf(start);
          }
          break;
        case ABS_DOWN_INDEX:
          if (down) {
            return Z.valueOf(start);
          }
          break;
        case UNIT_INDEX:
          if (up || down) {
            return Z.valueOf(start);
          }
          break;
        case CROSS_INDEX:
          if (sign != 0) {
            return Z.valueOf(mIndex - 1);
          }
          break;
        case CROSS_END:
          if (sign != 0) {
            return last;
          }
          break;
        default:
          if (start != 1) {
            return first;
          }
          break;
      }
    }
  }
}
