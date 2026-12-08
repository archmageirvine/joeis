package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;

/**
 * Counts inversion sequences by deleting their largest value.
 * The recurrences are from Sections 3.4--3.8 of
 * <a href="https://arxiv.org/abs/2407.07701">Testart</a>.
 * @author Gregory Morse
 */
public class InversionSequenceUniqueMaximum extends Sequence0 {

  /** Avoided pattern pairs. */
  protected enum Pattern {
    /** Avoid 000 and 201. */
    P000_201,
    /** Avoid 100 and 110. */
    P100_110,
    /** Avoid 100 and 101. */
    P100_101,
    /** Avoid 110 and 201. */
    P110_201,
    /** Avoid 101 and 210. */
    P101_210
  }

  private final Pattern mPattern;
  private final boolean mShort;
  private final boolean mWindow;
  private final boolean mCornerHistory;
  private Z[][] mPrevious = {};
  private Z[][] mOlder = {};
  private Z[][] mCumulative = {};
  private Z[][] mBandOne = {};
  private Z[][] mBandTwo = {};
  private Z[][] mBandThree = {};
  private Z[] mAllByMaximum = {};
  private final List<Z[]> mHistoricalTotals = new ArrayList<>();
  private final List<Z[]> mHistoricalCorner = new ArrayList<>();
  private Z mAll = Z.ZERO;
  private int mN = -1;

  /**
   * Construct the series for the indicated pattern pair.
   * @param pattern pattern pair to avoid
   */
  protected InversionSequenceUniqueMaximum(final Pattern pattern) {
    mPattern = pattern;
    mShort = pattern == Pattern.P000_201 || pattern == Pattern.P100_110;
    mWindow = pattern == Pattern.P100_101 || pattern == Pattern.P101_210;
    mCornerHistory = pattern == Pattern.P110_201 || pattern == Pattern.P101_210;
    mHistoricalTotals.add(new Z[0]);
    mHistoricalCorner.add(new Z[0]);
  }

  private static Z get(final Z[] row, final int column) {
    return column < row.length && row[column] != null ? row[column] : Z.ZERO;
  }

  private static Z get(final Z[][] rows, final int maximum, final int position) {
    return maximum < rows.length ? get(rows[maximum], position) : Z.ZERO;
  }

  private void updateHistory(final Z[][] next, final Z[] totals) {
    final Z[] all = new Z[mN];
    final Z[] corner = mCornerHistory ? new Z[mN] : null;
    final Z[][] cumulative = mWindow ? new Z[mN][] : null;
    final Z[][] band = mWindow ? new Z[mN][] : null;
    for (int s = 0; s < mN; ++s) {
      all[s] = get(mAllByMaximum, s).add(totals[s]);
      if (mCornerHistory) {
        corner[s] = next[s][mN];
        if (mPattern == Pattern.P101_210) {
          corner[s] = corner[s].add(get(mHistoricalCorner.get(mN - 1), s));
        }
      }
      if (mWindow) {
        cumulative[s] = new Z[mN + 1];
        band[s] = new Z[mN + 1];
        for (int p = s + 1; p <= mN; ++p) {
          // H(n,s,p) = sum_{ell <= n} a(ell,s,p).
          cumulative[s][p] = get(mCumulative, s, p).add(next[s][p]);
          // B(n,s,p) = sum_{q <= p} H(n-p+q,s,q).
          band[s][p] = cumulative[s][p].add(get(mBandOne, s, p - 1));
        }
      }
    }
    if (mPattern == Pattern.P110_201) {
      mHistoricalTotals.add(all);
    }
    if (mCornerHistory) {
      mHistoricalCorner.add(corner);
    }
    if (mWindow) {
      if (mPattern == Pattern.P100_101) {
        mBandThree = mBandTwo;
      }
      mBandTwo = mBandOne;
      mBandOne = band;
      mCumulative = cumulative;
    }
    mAllByMaximum = all;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // a(n,m,p) counts words with a unique maximum m at position p.
    final Z[][] next = new Z[mN][mN + 1];
    Arrays.fill(next[0], Z.ZERO);
    if (mN == 1) {
      next[0][1] = Z.ONE;
    }
    final Z[] byPosition = new Z[mN + 1];
    final Z[] totals = new Z[mN];
    Arrays.fill(byPosition, Z.ZERO);
    totals[0] = next[0][1];
    for (int s = 0; s < mN - 1; ++s) {
      Z before = get(mPrevious, s, s + 1);
      Z older = mShort ? get(mOlder, s, s + 1) : Z.ZERO;
      Z weighted = Z.ZERO;
      Z history = mWindow ? get(mCumulative, s, s + 1) : Z.ZERO;
      Z sum = Z.ZERO;
      for (int p = s + 2; p <= mN; ++p) {
        final Z last = get(mPrevious, s, p);
        final Z earlier = mShort ? get(mOlder, s, p) : Z.ZERO;
        final Z h = mWindow ? get(mCumulative, s, p) : Z.ZERO;
        final Z add;
        if (mPattern == Pattern.P000_201) {
          weighted = weighted.add(older);
          add = before.add(last).add(weighted).add(earlier).subtract(p == mN ? older.add(earlier) : Z.ZERO);
        } else if (p >= mN - 1) {
          add = mAllByMaximum[s];
        } else {
          switch (mPattern) {
            case P100_110:
              add = last.multiply(mN - (long) p).add(before).add(older);
              break;
            case P100_101:
              add = last.multiply(mN - (long) p).add(history).subtract(get(mBandThree, s, p - 1));
              break;
            case P110_201:
              add = before.add(last).add(get(mHistoricalTotals.get(p - 1), s)).add(get(mHistoricalCorner.get(p), s));
              break;
            default:
              add = history.add(h).add(get(mHistoricalCorner.get(p - 1), s)).subtract(get(mBandTwo, s, p - 1));
              break;
          }
        }
        before = before.add(last);
        older = older.add(earlier);
        history = history.add(h);
        byPosition[p] = byPosition[p].add(add);
        next[s + 1][p] = byPosition[p];
        sum = sum.add(byPosition[p]);
      }
      totals[s + 1] = sum;
    }
    Z result = Z.ZERO;
    for (int m = 0; m < mN; ++m) {
      result = result.add(totals[m]);
      if (mPattern == Pattern.P000_201 && m < mPrevious.length) {
        for (int p = m + 1; p < mN; ++p) {
          result = result.add(mPrevious[m][p].multiply(mN - (long) p));
        }
      }
    }
    updateHistory(next, totals);
    if (mShort) {
      mOlder = mPrevious;
    }
    mPrevious = next;
    if (mPattern == Pattern.P000_201) {
      return result;
    }
    mAll = mAll.add(result);
    return mAll;
  }

}
