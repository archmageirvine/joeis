package irvine.oeis.triangle;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Bargraphs by semiperimeter and a path statistic.
 * Each horizontal run is labelled by the vertical steps immediately before
 * and after it. Thus a peak or valley is known even at its first column.
 * @author Gregory Morse
 */
public abstract class BargraphTriangle extends AbstractSequence {

  /** Vertical steps and horizontal runs (one or several steps). */
  protected enum Step {
    UP, DOWN, UHU, UHD, DHU, DHD, UHHU, UHHD, DHHU, DHHD
  }

  /** Contribution of a transition at the indicated height. */
  @FunctionalInterface
  protected interface Weight {
    int weight(Step from, Step to, int height);
  }

  private final int mFirst;
  /** Update the statistic on a path of semiperimeter n ending at height h. */
  @FunctionalInterface
  protected interface Statistic {
    int update(Step from, Step to, int h, int n, int k);
  }

  private final Statistic mStatistic;
  private int mN = 1;
  private Z[][][] mPaths = new Z[2][Step.values().length][];
  private Z[] mRow = {};
  private int mK;

  /**
   * Construct the triangle.
   * @param offset first semiperimeter
   * @param first first column
   * @param weight contribution of a step
   */
  protected BargraphTriangle(final int offset, final int first, final Weight weight) {
    this(offset, first, (s, t, h, n, k) -> k + weight.weight(s, t, h));
  }

  /**
   * Construct the triangle.
   * @param offset first semiperimeter
   * @param first first column
   * @param statistic update rule
   */
  protected BargraphTriangle(final int offset, final int first, final Statistic statistic) {
    super(offset);
    mFirst = first;
    mStatistic = statistic;
    mPaths[1][Step.UP.ordinal()] = new Z[] {Z.ONE};
    if (offset == 1) {
      mRow = new Z[] {Z.ZERO};
    }
  }

  private void add(final int h, final Step from, final Z[][] target, final Step to) {
    final Z[] a = mPaths[h][from.ordinal()];
    if (a != null) {
      Z[] b = target[to.ordinal()];
      // Start at the largest index to allocate just once for additive statistics.
      for (int k = a.length - 1; k >= 0; --k) {
        if (a[k] != null) {
          final int index = mStatistic.update(from, to, h, mN, k);
          if (b == null) {
            b = new Z[index + 1];
          } else if (index >= b.length) {
            b = Arrays.copyOf(b, index + 1);
          }
          b[index] = b[index] == null ? a[k] : b[index].add(a[k]);
        }
      }
      target[to.ordinal()] = b;
    }
  }

  private void advance() {
    // Up and horizontal steps each cost one unit of semiperimeter.
    final Z[][][] next = new Z[mN + 2][Step.values().length][];
    for (int h = 1; h <= mN; ++h) {
      add(h, Step.UP, next[h + 1], Step.UP);
      add(h, Step.UP, next[h], Step.UHU);
      add(h, Step.UP, next[h], Step.UHD);
      add(h, Step.DOWN, next[h], Step.DHU);
      add(h, Step.DOWN, next[h], Step.DHD);
      add(h, Step.UHU, next[h], Step.UHHU);
      add(h, Step.UHHU, next[h], Step.UHHU);
      add(h, Step.UHD, next[h], Step.UHHD);
      add(h, Step.UHHD, next[h], Step.UHHD);
      add(h, Step.DHU, next[h], Step.DHHU);
      add(h, Step.DHHU, next[h], Step.DHHU);
      add(h, Step.DHD, next[h], Step.DHHD);
      add(h, Step.DHHD, next[h], Step.DHHD);
      add(h, Step.UHU, next[h + 1], Step.UP);
      add(h, Step.UHHU, next[h + 1], Step.UP);
      add(h, Step.DHU, next[h + 1], Step.UP);
      add(h, Step.DHHU, next[h + 1], Step.UP);
    }
    mPaths = next;
    // Descents cost nothing. Only paths returning to ground level are complete.
    for (int h = ++mN; h > 0; --h) {
      add(h, Step.DOWN, next[h - 1], Step.DOWN);
      add(h, Step.UHD, next[h - 1], Step.DOWN);
      add(h, Step.UHHD, next[h - 1], Step.DOWN);
      add(h, Step.DHD, next[h - 1], Step.DOWN);
      add(h, Step.DHHD, next[h - 1], Step.DOWN);
    }
    mRow = next[0][Step.DOWN.ordinal()];
    mK = mFirst;
  }

  @Override
  public Z next() {
    if (mK >= mRow.length) {
      advance();
    }
    final Z res = mRow[mK++];
    return res == null ? Z.ZERO : res;
  }
}
