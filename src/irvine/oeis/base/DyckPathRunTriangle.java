package irvine.oeis.base;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Counts Dyck paths by statistics of their runs, plateaux and pyramids.
 * @author Gregory Morse
 */
public class DyckPathRunTriangle extends Sequence0 {

  /** Which paths are counted. */
  public enum Mode {
    /** Complete Dyck paths. */
    DYCK,
    /** Complete paths with runs of at most two steps. */
    SHORT_RUNS,
    /** Complete paths with runs of at least two steps. */
    NO_UNIT_RUN,
    /** Nonnegative prefixes, indexed by length. */
    PREFIX,
    /** Ground-level horizontal steps are allowed, indexed by length. */
    DISPERSED
  }

  /** Statistic of the paths. */
  public enum Statistic {
    /** Unit ascents starting at even height. */
    EVEN_UNIT_ASCENTS,
    /** Unit ascents starting at odd height. */
    ODD_UNIT_ASCENTS,
    /** Number of unit ascents minus number of unit descents. */
    UNIT_DIFFERENCE,
    /** Number of unit ascents plus number of unit descents. */
    UNIT_RUNS,
    /** Number of unit ascents. */
    UNIT_ASCENTS,
    /** Number of peak plateaux. */
    PLATEAUX,
    /** Number of peaks within peak plateaux. */
    PLATEAU_PEAKS,
    /** Number of plateaux containing at least two peaks. */
    DOUBLE_PLATEAUX,
    /** Peaks at odd height. */
    ODD_PEAKS,
    /** Peaks at even height. */
    EVEN_PEAKS,
    /** Pyramids based at height zero. */
    BASE_PYRAMIDS,
    /** Pyramids of height two based at height zero. */
    BASE_DOUBLE_PEAKS,
    /** Sum of the heights of maximal pyramids. */
    PYRAMID_WEIGHT
  }

  private static final class State {
    private final int mHeight;
    private final int mRun;
    private final int mExtra;
    private final int mValue;

    private State(final int height, final int run, final int extra, final int value) {
      mHeight = height;
      mRun = run;
      mExtra = extra;
      mValue = value;
    }

    @Override
    public int hashCode() {
      return ((31 * mHeight + mRun) * 31 + mExtra) * 31 + mValue;
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof State)) {
        return false;
      }
      final State that = (State) obj;
      return mHeight == that.mHeight && mRun == that.mRun && mExtra == that.mExtra && mValue == that.mValue;
    }
  }

  private final Mode mMode;
  private final Statistic mStatistic;
  private final IntUnaryOperator mLastColumn;
  private Map<State, Z> mLayer = Map.of(new State(0, 0, 0, 0), Z.ONE);
  private int mN = -1;
  private int mStep = 0;
  private int mColumn = 0;
  private Z[] mRow = {};

  /**
   * Construct the distribution.
   * @param mode path type
   * @param statistic statistic on the path
   * @param lastColumn rule for the last column of row n
   */
  protected DyckPathRunTriangle(final Mode mode, final Statistic statistic, final IntUnaryOperator lastColumn) {
    mMode = mode;
    mStatistic = statistic;
    mLastColumn = lastColumn;
  }

  private void move(final Map<State, Z> next, final State s, final int step, final Z count) {
    final int oldRun = s.mRun;
    if ((mMode == Mode.SHORT_RUNS && step != 0 && oldRun == 2 * step)
      || (mMode == Mode.NO_UNIT_RUN && Math.abs(oldRun) == 1 && oldRun != step)) {
      return;
    }
    final int height = s.mHeight + step;
    final boolean down = step < 0;
    final boolean peak = down && oldRun > 0;
    final boolean unitAscent = down && oldRun == 1;
    final boolean unitDescent = step > 0 && oldRun == -1;
    int extra = s.mExtra;
    int value = s.mValue;
    switch (mStatistic) {
      case EVEN_UNIT_ASCENTS:
      case ODD_UNIT_ASCENTS:
        if (unitAscent && ((s.mHeight - 1) & 1) == (mStatistic == Statistic.ODD_UNIT_ASCENTS ? 1 : 0)) {
          ++value;
        }
        break;
      case UNIT_DIFFERENCE:
      case UNIT_RUNS:
        if (unitAscent) {
          ++value;
        }
        if (unitDescent) {
          value += mStatistic == Statistic.UNIT_DIFFERENCE ? -1 : 1;
        }
        break;
      case UNIT_ASCENTS:
        if (unitAscent) {
          ++value;
        }
        break;
      case ODD_PEAKS:
      case EVEN_PEAKS:
        if (peak && (s.mHeight & 1) == (mStatistic == Statistic.ODD_PEAKS ? 1 : 0)) {
          ++value;
        }
        break;
      case PLATEAUX:
      case PLATEAU_PEAKS:
      case DOUBLE_PLATEAUX:
        // The extra up-step starts a plateau candidate. A single up
        // extends it; the second down at its end completes the match.
        if (peak) {
          extra = oldRun >= 2 ? 1 : (extra == 0 ? 0 : extra + 1);
        } else if (down && oldRun == -1 && extra > 0) {
          if (mStatistic == Statistic.PLATEAU_PEAKS) {
            value += extra;
          } else if (mStatistic != Statistic.DOUBLE_PLATEAUX || extra >= 2) {
            ++value;
          }
          extra = 0;
        } else if (step > 0 && oldRun > 0) {
          extra = 0;
        }
        break;
      case BASE_PYRAMIDS:
      case BASE_DOUBLE_PEAKS:
        // Phase 1 is an ascent from ground, phase 2 its matching descent.
        if (step > 0) {
          extra = s.mHeight == 0 ? 1 : (extra == 2 ? 0 : extra);
        } else if (down) {
          if (peak) {
            extra = extra == 1 && (mStatistic == Statistic.BASE_PYRAMIDS || s.mHeight == 2) ? 2 : 0;
          }
          if (height == 0) {
            value += extra == 2 ? 1 : 0;
            extra = 0;
          }
        } else {
          extra = 0;
        }
        break;
      case PYRAMID_WEIGHT:
        // At a peak the maximal pyramid is limited by the shorter run.
        // Charge its height one unit per down-step until the up-run ends.
        if (down) {
          if (peak) {
            extra = oldRun;
          }
          if (extra > 0) {
            ++value;
            --extra;
          }
        } else {
          extra = 0;
        }
        break;
      default:
        throw new IllegalStateException();
    }
    final int cap = step > 0 && mStatistic == Statistic.PYRAMID_WEIGHT ? Integer.MAX_VALUE : 2;
    final int run = step * (Integer.signum(oldRun) == step ? Math.min(cap, Math.abs(oldRun) + 1) : 1);
    next.merge(new State(height, run, extra, value), count, Z::add);
  }

  private Z[] row(final int n) {
    final int target = mMode == Mode.PREFIX || mMode == Mode.DISPERSED ? n : 2 * n;
    while (mStep < target) {
      final Map<State, Z> next = new HashMap<>();
      for (final Map.Entry<State, Z> entry : mLayer.entrySet()) {
        final State s = entry.getKey();
        final Z count = entry.getValue();
        move(next, s, 1, count);
        if (s.mHeight > 0) {
          move(next, s, -1, count);
        } else if (mMode == Mode.DISPERSED) {
          move(next, s, 0, count);
        }
      }
      mLayer = next;
      ++mStep;
    }
    final Z[] counts = new Z[Math.max(0, mLastColumn.applyAsInt(n)) + 1];
    Arrays.fill(counts, Z.ZERO);
    for (final Map.Entry<State, Z> entry : mLayer.entrySet()) {
      final State s = entry.getKey();
      if ((mMode == Mode.PREFIX || s.mHeight == 0) && (mMode != Mode.NO_UNIT_RUN || Math.abs(s.mRun) != 1)) {
        int k = s.mValue;
        if (s.mRun == -1) {
          k += mStatistic == Statistic.UNIT_RUNS ? 1 : (mStatistic == Statistic.UNIT_DIFFERENCE ? -1 : 0);
        }
        if (k >= 0 && k < counts.length) {
          counts[k] = counts[k].add(entry.getValue());
        }
      }
    }
    return counts;
  }

  @Override
  public Z next() {
    if (mColumn == mRow.length) {
      mRow = row(++mN);
      mColumn = 0;
    }
    return mRow[mColumn++];
  }
}
