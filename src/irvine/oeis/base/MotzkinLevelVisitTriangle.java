package irvine.oeis.base;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Number of visits to a marked level in Motzkin paths.
 * @author Gregory Morse
 */
public class MotzkinLevelVisitTriangle extends Sequence0 {

  private static final class State {
    private final int mHeight;
    private final int mLevel;
    private final int mVisits;

    private State(final int height, final int level, final int visits) {
      mHeight = height;
      mLevel = level;
      mVisits = visits;
    }

    @Override
    public int hashCode() {
      return (31 * mHeight + mLevel) * 31 + mVisits;
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof State)) {
        return false;
      }
      final State that = (State) obj;
      return mHeight == that.mHeight && mLevel == that.mLevel && mVisits == that.mVisits;
    }
  }

  private final boolean mAll;
  private Map<State, Z> mMaxima = Map.of(new State(0, 0, 1), Z.ONE);
  private Map<State, Z> mLower = Map.of();
  private Z[] mRow = {Z.ONE};
  private int mK = 0;

  /**
   * Construct a triangle of visits.
   * @param all mark every visited height, rather than only the maximum
   */
  protected MotzkinLevelVisitTriangle(final boolean all) {
    mAll = all;
  }

  private void advance() {
    final Map<State, Z> maxima = new HashMap<>();
    final Map<State, Z> lower = new HashMap<>();
    for (final Map.Entry<State, Z> entry : mMaxima.entrySet()) {
      final State s = entry.getKey();
      for (int h = Math.max(0, s.mHeight - 1); h <= s.mHeight + 1; ++h) {
        if (h > s.mLevel) {
          maxima.merge(new State(h, h, 1), entry.getValue(), Z::add);
          if (mAll) {
            lower.merge(new State(h, s.mLevel, s.mVisits), entry.getValue(), Z::add);
          }
        } else {
          maxima.merge(new State(h, s.mLevel, s.mVisits + (h == s.mLevel ? 1 : 0)), entry.getValue(), Z::add);
        }
      }
    }
    if (mAll) {
      // When a higher level is first reached, the old mark becomes fixed.
      // Each path then carries one copy for every previously reached level.
      for (final Map.Entry<State, Z> entry : mLower.entrySet()) {
        final State s = entry.getKey();
        for (int h = Math.max(0, s.mHeight - 1); h <= s.mHeight + 1; ++h) {
          lower.merge(new State(h, s.mLevel, s.mVisits + (h == s.mLevel ? 1 : 0)), entry.getValue(), Z::add);
        }
      }
    }
    mMaxima = maxima;
    mLower = lower;
  }

  private void tally(final Map<State, Z> states) {
    for (final Map.Entry<State, Z> entry : states.entrySet()) {
      final State s = entry.getKey();
      if (s.mHeight == 0) {
        final int k = s.mVisits - 1;
        mRow[k] = mRow[k].add(entry.getValue());
      }
    }
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      advance();
      mRow = new Z[mRow.length + 1];
      Arrays.fill(mRow, Z.ZERO);
      tally(mMaxima);
      tally(mLower);
      mK = 0;
    }
    return mRow[mK++];
  }
}
