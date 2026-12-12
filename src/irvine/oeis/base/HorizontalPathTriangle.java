package irvine.oeis.base;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Counts Motzkin and Schroeder paths by step and run statistics.
 * @author Gregory Morse
 */
public class HorizontalPathTriangle extends AbstractSequence {

  /** Which paths are counted. */
  public enum Mode {
    /** Complete Motzkin paths. */
    MOTZKIN,
    /** Motzkin paths avoiding UD. */
    PEAKLESS,
    /** Complete Schroeder paths, indexed by semilength. */
    SCHROEDER,
    /** Schroeder paths with no peak at height one. */
    HILL_FREE_SCHROEDER,
    /** Nonnegative Motzkin prefixes, indexed by length. */
    PREFIX,
    /** Horizontal steps allowed only at height zero. */
    DISPERSED,
    /** Motzkin paths starting with an up-step. */
    INITIAL_UP
  }

  /** Which statistic determines the column of a path. */
  public enum Statistic {
    /** Up-steps starting from ground level. */
    BASE_UP,
    /** Factors DU. */
    VALLEY,
    /** Factors UH^jD for j &gt;= 0. */
    HUMP,
    /** Factors UH^jU and DH^jD for j &gt; 0. */
    REPEATED_AFTER_GAP,
    /** Total horizontal steps in factors DH^jU. */
    VALLEY_GAP_SIZE,
    /** Peaks at height one. */
    BASE_PEAK,
    /** Down-steps ending at ground level. */
    RETURN,
    /** Factors UH^jU for j &gt; 0. */
    UP_AFTER_GAP,
    /** Abscissa of the first down-step back to ground. */
    FIRST_RETURN,
    /** Factors UD. */
    PEAK,
    /** Maximum height. */
    MAX_HEIGHT,
    /** Humps starting at ground level. */
    BASE_HUMP,
    /** Humps starting at positive height. */
    HIGH_HUMP,
    /** Peaks at odd height. */
    ODD_PEAK,
    /** Peaks at even height. */
    EVEN_PEAK,
    /** Total horizontal steps in humps. */
    HUMP_GAP_SIZE,
    /** Factors UH^jU, DH^jU, DH^jD for j &gt; 0. */
    NOT_HUMP_AFTER_GAP,
    /** Horizontal steps at positive height. */
    HIGH_FLAT,
    /** Factors DH^jU for j &gt; 0. */
    VALLEY_AFTER_GAP,
    /** Up-steps starting at even height. */
    EVEN_UP,
    /** Up-steps starting at odd height. */
    ODD_UP,
    /** Factors HH. */
    FLAT_PAIR,
    /** Humps containing at least one horizontal step. */
    PLATFORM,
    /** Maximal runs of horizontal steps. */
    FLAT_RUN,
    /** Factors UH. */
    UH,
    /** Maximal runs of up-steps. */
    ASCENT,
    /** Factors UDH starting at ground level. */
    BASE_UDH,
    /** Factors UHD. */
    UHD,
    /** Factors UHD starting at ground level. */
    BASE_UHD,
    /** Maximal runs of up-steps or horizontal steps. */
    WEAK_ASCENT,
    /** Steps with at least one endpoint at ground level. */
    TOUCH,
    /** Factors HU. */
    HU,
    /** Vertices on top of humps. */
    WEAK_PEAK,
    /** Steps ending at ground level. */
    GROUND_CONTACT;

    private int gapLimit() {
      switch (this) {
        case VALLEY_GAP_SIZE:
        case HUMP_GAP_SIZE:
        case WEAK_PEAK:
          return Integer.MAX_VALUE;
        case UHD:
        case BASE_UHD:
          return 2;
        default:
          return 1;
      }
    }

    private boolean needsDirectionInGap() {
      switch (this) {
        case HUMP:
        case REPEATED_AFTER_GAP:
        case VALLEY_GAP_SIZE:
        case UP_AFTER_GAP:
        case BASE_HUMP:
        case HIGH_HUMP:
        case HUMP_GAP_SIZE:
        case NOT_HUMP_AFTER_GAP:
        case VALLEY_AFTER_GAP:
        case PLATFORM:
        case UHD:
        case BASE_UHD:
        case WEAK_PEAK:
          return true;
        default:
          return false;
      }
    }
  }

  private static final class State {
    private final int mHeight;
    private final int mDirection;
    private final int mFlats;
    private final boolean mHill;
    private final int mValue;

    private State(final int height, final int direction, final int flats, final boolean hill, final int value) {
      mHeight = height;
      mDirection = direction;
      mFlats = flats;
      mHill = hill;
      mValue = value;
    }

    @Override
    public int hashCode() {
      return (((31 * mHeight + mDirection) * 31 + mFlats) * 31 + (mHill ? 1 : 0)) * 31 + mValue;
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof State)) {
        return false;
      }
      final State that = (State) obj;
      return mHeight == that.mHeight && mDirection == that.mDirection && mFlats == that.mFlats
        && mHill == that.mHill && mValue == that.mValue;
    }
  }

  private final Mode mMode;
  private final Statistic mStatistic;
  private final int mFirstColumn;
  private final IntUnaryOperator mLastColumn;
  private final int mHorizontalLength;
  private final int mGapLimit;
  private final boolean mTrackDirectionInGap;
  private Map<State, Z> mLayer = Map.of(new State(0, 0, 0, false, 0), Z.ONE);
  private Map<State, Z> mPreviousLayer = Map.of();
  private Z[] mRow = {};
  private int mN;
  private int mColumn;
  private int mX = 0;

  /**
   * Construct the distribution.
   * @param offset sequence offset
   * @param mode path type
   * @param statistic statistic on the path
   * @param firstRow index of the first row
   * @param firstColumn first column of every row
   * @param lastColumn rule for the last column, or null to end at the largest attained value
   */
  protected HorizontalPathTriangle(final int offset, final Mode mode, final Statistic statistic,
                                   final int firstRow, final int firstColumn, final IntUnaryOperator lastColumn) {
    super(offset);
    mMode = mode;
    mStatistic = statistic;
    mN = firstRow;
    mFirstColumn = firstColumn;
    mColumn = 0;
    mLastColumn = lastColumn;
    mHorizontalLength = mode == Mode.SCHROEDER || mode == Mode.HILL_FREE_SCHROEDER ? 2 : 1;
    mGapLimit = statistic.gapLimit();
    mTrackDirectionInGap = statistic.needsDirectionInGap();
  }

  private int score(final State s, final int step, final int height, final boolean peak) {
    final boolean up = step > 0;
    final boolean down = step < 0;
    final boolean flat = step == 0;
    final boolean directUp = s.mDirection > 0 && s.mFlats == 0;
    final boolean directDown = s.mDirection < 0 && s.mFlats == 0;
    final boolean hump = down && s.mDirection > 0;
    final int old = s.mValue;
    final int h = s.mHeight;
    switch (mStatistic) {
      case BASE_UP:
        return up && h == 0 ? old + 1 : old;
      case VALLEY:
        return up && directDown ? old + 1 : old;
      case HUMP:
        return hump ? old + 1 : old;
      case REPEATED_AFTER_GAP:
        return !flat && s.mDirection == step && s.mFlats > 0 ? old + 1 : old;
      case VALLEY_GAP_SIZE:
        return up && s.mDirection < 0 ? old + s.mFlats : old;
      case BASE_PEAK:
        return peak && h == 1 ? old + 1 : old;
      case RETURN:
        return down && height == 0 ? old + 1 : old;
      case UP_AFTER_GAP:
        return up && s.mDirection > 0 && s.mFlats > 0 ? old + 1 : old;
      case FIRST_RETURN:
        return old == 0 && down && height == 0 ? mX + 1 : old;
      case PEAK:
        return peak ? old + 1 : old;
      case MAX_HEIGHT:
        return Math.max(old, height);
      case BASE_HUMP:
        return hump && h == 1 ? old + 1 : old;
      case HIGH_HUMP:
        return hump && h > 1 ? old + 1 : old;
      case ODD_PEAK:
        return peak && (h & 1) == 1 ? old + 1 : old;
      case EVEN_PEAK:
        return peak && (h & 1) == 0 ? old + 1 : old;
      case HUMP_GAP_SIZE:
        return hump ? old + s.mFlats : old;
      case NOT_HUMP_AFTER_GAP:
        return !flat && s.mDirection != 0 && s.mFlats > 0 && !hump ? old + 1 : old;
      case HIGH_FLAT:
        return flat && h > 0 ? old + 1 : old;
      case VALLEY_AFTER_GAP:
        return up && s.mDirection < 0 && s.mFlats > 0 ? old + 1 : old;
      case EVEN_UP:
        return up && (h & 1) == 0 ? old + 1 : old;
      case ODD_UP:
        return up && (h & 1) == 1 ? old + 1 : old;
      case FLAT_PAIR:
        return flat && s.mFlats > 0 ? old + 1 : old;
      case PLATFORM:
        return hump && s.mFlats > 0 ? old + 1 : old;
      case FLAT_RUN:
        return flat && s.mFlats == 0 ? old + 1 : old;
      case UH:
        return flat && directUp ? old + 1 : old;
      case ASCENT:
        return up && !directUp ? old + 1 : old;
      case BASE_UDH:
        return flat && s.mHill ? old + 1 : old;
      case UHD:
        return hump && s.mFlats == 1 ? old + 1 : old;
      case BASE_UHD:
        return hump && s.mFlats == 1 && h == 1 ? old + 1 : old;
      case WEAK_ASCENT:
        return !down && (directDown || mX + 1 == (flat ? mHorizontalLength : 1)) ? old + 1 : old;
      case TOUCH:
        return h == 0 || height == 0 ? old + 1 : old;
      case HU:
        return up && s.mFlats > 0 ? old + 1 : old;
      case WEAK_PEAK:
        return hump ? old + s.mFlats + 1 : old;
      case GROUND_CONTACT:
        return height == 0 ? old + 1 : old;
      default:
        throw new IllegalStateException();
    }
  }

  private void move(final Map<State, Z> next, final State s, final int step, final Z count) {
    final int height = s.mHeight + step;
    final boolean flat = step == 0;
    final boolean peak = step < 0 && s.mDirection > 0 && s.mFlats == 0;
    if (peak && (mMode == Mode.PEAKLESS || (mMode == Mode.HILL_FREE_SCHROEDER && s.mHeight == 1))) {
      return;
    }
    final int direction = flat && mTrackDirectionInGap ? s.mDirection : step;
    final int flats = flat ? Math.min(mGapLimit, s.mFlats + 1) : 0;
    final boolean hill = mStatistic == Statistic.BASE_UDH && peak && s.mHeight == 1;
    next.merge(new State(height, direction, flats, hill, score(s, step, height, peak)), count, Z::add);
  }

  private void advance() {
    final Map<State, Z> next = new HashMap<>();
    for (final Map.Entry<State, Z> entry : mLayer.entrySet()) {
      final State s = entry.getKey();
      move(next, s, 1, entry.getValue());
      if (s.mHeight > 0) {
        move(next, s, -1, entry.getValue());
      }
    }
    if (mMode != Mode.INITIAL_UP || mX > 0) {
      final Map<State, Z> horizontal = mHorizontalLength == 1 ? mLayer : mPreviousLayer;
      for (final Map.Entry<State, Z> entry : horizontal.entrySet()) {
        if (mMode != Mode.DISPERSED || entry.getKey().mHeight == 0) {
          move(next, entry.getKey(), 0, entry.getValue());
        }
      }
    }
    // At abscissa x+1 the vertical predecessor is x; a wide horizontal
    // step instead starts at x-1, so only two successive layers are needed.
    if (mHorizontalLength == 2) {
      mPreviousLayer = mLayer;
    }
    mLayer = next;
    ++mX;
  }

  private Z[] row(final int n) {
    final int target = mHorizontalLength * n;
    while (mX < target) {
      advance();
    }
    final int last = mLastColumn == null ? target : mLastColumn.applyAsInt(n);
    final Z[] counts = new Z[last - mFirstColumn + 1];
    Arrays.fill(counts, Z.ZERO);
    int right = 0;
    for (final Map.Entry<State, Z> entry : mLayer.entrySet()) {
      final State s = entry.getKey();
      final int k = s.mValue - mFirstColumn;
      if ((mMode == Mode.PREFIX || s.mHeight == 0) && k >= 0 && k < counts.length) {
        counts[k] = counts[k].add(entry.getValue());
        right = Math.max(right, k);
      }
    }
    return mLastColumn == null ? Arrays.copyOf(counts, right + 1) : counts;
  }

  @Override
  public Z next() {
    if (mColumn == mRow.length) {
      mRow = row(mN++);
      mColumn = 0;
    }
    return mRow[mColumn++];
  }
}
