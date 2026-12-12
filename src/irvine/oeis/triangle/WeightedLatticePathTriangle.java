package irvine.oeis.triangle;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Weighted lattice paths by total step weight and a path statistic.
 * The light flat and down steps have weight one; the heavy flat and up steps have weight two.
 * @author Gregory Morse
 */
public class WeightedLatticePathTriangle extends AbstractSequence {

  /** The permitted heights and endpoints. */
  public enum Mode {
    /** Unrestricted bridge. */
    FREE,
    /** Nonnegative bridge. */
    EXCURSION,
    /** Nonnegative path with unrestricted endpoint height. */
    MEANDER
  }

  /** The statistic marking the columns. */
  public enum Statistic {
    /** Up steps. */
    UP,
    /** Light flat steps. */
    LIGHT,
    /** Heavy flat steps. */
    HEAVY,
    /** Flat steps of either weight. */
    FLAT,
    /** Heavy flat steps at height zero. */
    GROUND_HEAVY,
    /** Flat steps of either weight at height zero. */
    GROUND_FLAT,
    /** Down steps ending at height zero. */
    DOWN_RETURN,
    /** Nonflat steps ending at height zero. */
    RETURN,
    /** Down steps followed by an up step. */
    VALLEY,
    /** Up steps followed by a down step. */
    PEAK,
    /** Endpoint height. */
    HEIGHT,
    /** Area below the bridge. */
    AREA,
    /** Adjacent light flat steps. */
    LIGHT_PAIR,
    /** Adjacent heavy flat steps. */
    HEAVY_PAIR,
    /** Area below the bridge with its height capped at one. */
    BASE_AREA,
    /** Maximal runs of up steps. */
    ASCENT,
    /** Unweighted length. */
    LENGTH,
    /** One light flat step between an up and a down step. */
    LIGHT_HUMP,
    /** One heavy flat step between an up and a down step. */
    HEAVY_HUMP,
    /** One flat step of either weight between an up and a down step. */
    SINGLE_FLAT_HUMP,
    /** Two up steps immediately followed by two down steps. */
    DOUBLE_RISE_FALL,
    /** Vertices on top of a hump. */
    WEAK_PEAK
  }

  private static final int LIGHT = 1;
  private static final int HEAVY = 2;
  private static final int UP = 3;
  private static final int DOWN = 4;
  private static final int BITS = 3;
  private static final int SYMBOL = (1 << BITS) - 1;

  private static final class State {
    private final int mHeight;
    private final int mMarks;
    private final int mSuffix;

    private State(final int height, final int marks, final int suffix) {
      mHeight = height;
      mMarks = marks;
      mSuffix = suffix;
    }

    @Override
    public int hashCode() {
      return 31 * (31 * mMarks + mHeight) + mSuffix;
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof State)) {
        return false;
      }
      final State other = (State) obj;
      return mHeight == other.mHeight && mMarks == other.mMarks && mSuffix == other.mSuffix;
    }
  }

  private final Mode mMode;
  private final Statistic mStatistic;
  private final int mSuffixMask;
  private Map<State, Z> mPrevious = Collections.emptyMap();
  private Map<State, Z> mCurrent = Collections.singletonMap(new State(0, 0, 0), Z.ONE);
  private Z[] mRow = {Z.ONE};
  private int mColumn = 0;
  private int mWeight = 0;

  /**
   * Construct the triangle.
   * @param mode path restriction
   * @param statistic column statistic
   */
  protected WeightedLatticePathTriangle(final Mode mode, final Statistic statistic) {
    super(0);
    mMode = mode;
    mStatistic = statistic;
    final int suffixLength;
    switch (statistic) {
      case VALLEY:
      case PEAK:
      case LIGHT_PAIR:
      case HEAVY_PAIR:
      case ASCENT:
        suffixLength = 1;
        break;
      case LIGHT_HUMP:
      case HEAVY_HUMP:
      case SINGLE_FLAT_HUMP:
        suffixLength = 2;
        break;
      case DOUBLE_RISE_FALL:
        suffixLength = 3;
        break;
      default:
        suffixLength = 0;
        break;
    }
    mSuffixMask = (1 << (BITS * suffixLength)) - 1;
  }

  private int increment(final State old, final int step, final int height) {
    final int last = old.mSuffix & SYMBOL;
    switch (mStatistic) {
      case UP:
        return step == UP ? 1 : 0;
      case LIGHT:
        return step == LIGHT ? 1 : 0;
      case HEAVY:
        return step == HEAVY ? 1 : 0;
      case FLAT:
        return step <= HEAVY ? 1 : 0;
      case GROUND_HEAVY:
        return step == HEAVY && height == 0 ? 1 : 0;
      case GROUND_FLAT:
        return step <= HEAVY && height == 0 ? 1 : 0;
      case DOWN_RETURN:
        return step == DOWN && height == 0 ? 1 : 0;
      case RETURN:
        return step >= UP && height == 0 ? 1 : 0;
      case VALLEY:
        return last == DOWN && step == UP ? 1 : 0;
      case PEAK:
        return last == UP && step == DOWN ? 1 : 0;
      case HEIGHT:
        return 0;
      case AREA:
        return height;
      case LIGHT_PAIR:
        return last == LIGHT && step == LIGHT ? 1 : 0;
      case HEAVY_PAIR:
        return last == HEAVY && step == HEAVY ? 1 : 0;
      case BASE_AREA:
        return height > 0 ? 1 : 0;
      case ASCENT:
        return step == UP && last != UP ? 1 : 0;
      case LENGTH:
        return 1;
      case LIGHT_HUMP:
        return step == DOWN && last == LIGHT && old.mSuffix >>> BITS == UP ? 1 : 0;
      case HEAVY_HUMP:
        return step == DOWN && last == HEAVY && old.mSuffix >>> BITS == UP ? 1 : 0;
      case SINGLE_FLAT_HUMP:
        return step == DOWN && last > 0 && last <= HEAVY && old.mSuffix >>> BITS == UP ? 1 : 0;
      case DOUBLE_RISE_FALL:
        return step == DOWN && old.mSuffix == ((UP << (2 * BITS)) | (UP << BITS) | DOWN) ? 1 : 0;
      case WEAK_PEAK:
        return step == DOWN ? old.mSuffix : 0;
      default:
        throw new IllegalStateException();
    }
  }

  private int suffix(final int old, final int step) {
    if (mStatistic == Statistic.WEAK_PEAK) {
      // One vertex after the up step, plus one per flat step before the down step.
      return step == UP ? 1 : step <= HEAVY && old > 0 ? old + 1 : 0;
    }
    return ((old << BITS) | step) & mSuffixMask;
  }

  private void append(final Map<State, Z> target, final Map<State, Z> source, final int step, final int change) {
    for (final Map.Entry<State, Z> entry : source.entrySet()) {
      final State old = entry.getKey();
      final int height = old.mHeight + change;
      if (mMode == Mode.FREE || height >= 0) {
        final State next = new State(height, old.mMarks + increment(old, step, height), suffix(old.mSuffix, step));
        target.merge(next, entry.getValue(), Z::add);
      }
    }
  }

  private int column(final State state) {
    return mStatistic == Statistic.HEIGHT ? state.mHeight : state.mMarks;
  }

  private void advance() {
    // Remove the final step: its weight selects one of the two previous layers.
    final Map<State, Z> next = new HashMap<>();
    append(next, mCurrent, LIGHT, 0);
    append(next, mCurrent, DOWN, -1);
    append(next, mPrevious, HEAVY, 0);
    append(next, mPrevious, UP, 1);
    mPrevious = mCurrent;
    mCurrent = next;
    ++mWeight;
    int lastColumn = mStatistic == Statistic.LENGTH ? mWeight : 0;
    for (final State state : next.keySet()) {
      if (mMode == Mode.MEANDER || state.mHeight == 0) {
        lastColumn = Math.max(lastColumn, column(state));
      }
    }
    mRow = new Z[lastColumn + 1];
    Arrays.fill(mRow, Z.ZERO);
    for (final Map.Entry<State, Z> entry : next.entrySet()) {
      final State state = entry.getKey();
      if (mMode == Mode.MEANDER || state.mHeight == 0) {
        final int k = column(state);
        mRow[k] = mRow[k].add(entry.getValue());
      }
    }
    mColumn = 0;
  }

  @Override
  public Z next() {
    if (mColumn == mRow.length) {
      advance();
    }
    return mRow[mColumn++];
  }
}
