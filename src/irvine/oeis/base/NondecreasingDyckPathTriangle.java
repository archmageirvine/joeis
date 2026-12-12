package irvine.oeis.base;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.util.Pair;

/**
 * Distributions on Dyck paths with nondecreasing valley heights.
 * @author Gregory Morse
 */
public class NondecreasingDyckPathTriangle extends AbstractSequence {

  /** Statistics of a complete path and their published column ranges. */
  public enum Statistic {
    /** Ground components with just one peak. */
    TRIANGLES(0, n -> n),
    /** Sum of the heights of the ground components with one peak. */
    TRIANGLE_HEIGHT_SUM(0, n -> n),
    /** Area under the path. */
    AREA(1, n -> n * n),
    /** Number of peaks at even height. */
    EVEN_PEAKS(0, n -> n - 1),
    /** Up-steps starting at even height. */
    EVEN_UPS(1, n -> n),
    /** Up-steps starting at odd height. */
    ODD_UPS(0, n -> n - 1),
    /** Double rises with an odd middle height. */
    ODD_DOUBLE_RISES(0, n -> n / 2),
    /** Double rises with an even middle height. */
    EVEN_DOUBLE_RISES(0, n -> (n - 1) / 2),
    /** Greatest height. */
    HEIGHT(1, n -> n);

    private final int mFirstColumn;
    private final IntUnaryOperator mLastColumn;

    Statistic(final int firstColumn, final IntUnaryOperator lastColumn) {
      mFirstColumn = firstColumn;
      mLastColumn = lastColumn;
    }

    private int update(final int value, final int height, final int up, final int down) {
      final int peak = height + up;
      final boolean triangle = height == 0 && up == down;
      switch (this) {
        case TRIANGLES:
          return value + (triangle ? 1 : 0);
        case TRIANGLE_HEIGHT_SUM:
          return value + (triangle ? up : 0);
        case AREA:
          return value + up * height + up * (up + 1) / 2 + down * peak - down * (down + 1) / 2;
        case EVEN_PEAKS:
          return value + 1 - (peak & 1);
        case EVEN_UPS:
          return value + (up + 1 - (height & 1)) / 2;
        case ODD_UPS:
          return value + (up + (height & 1)) / 2;
        case ODD_DOUBLE_RISES:
          return value + (up - (height & 1)) / 2;
        case EVEN_DOUBLE_RISES:
          return value + (up - 1 + (height & 1)) / 2;
        case HEIGHT:
          return Math.max(value, peak);
        default:
          throw new IllegalStateException();
      }
    }
  }

  private final Statistic mStatistic;
  private int mN;
  private int mColumn;
  private Z[] mRow = {};

  /**
   * Construct the distribution.
   * @param offset sequence offset
   * @param firstRow semilength of the first row
   * @param statistic statistic to distribute
   */
  protected NondecreasingDyckPathTriangle(final int offset, final int firstRow, final Statistic statistic) {
    super(offset);
    mN = firstRow - 1;
    mStatistic = statistic;
  }

  static Z[] distribution(final int n, final Statistic statistic) {
    if (n == 0) {
      return new Z[] {Z.ONE};
    }
    final Z[] counts = new Z[statistic.mLastColumn.applyAsInt(n) + 1];
    Arrays.fill(counts, Z.ZERO);
    final List<Map<Pair<Integer, Integer>, Z>> layers = new ArrayList<>();
    for (int i = 0; i < n; ++i) {
      layers.add(new HashMap<>());
    }
    layers.get(0).put(new Pair<>(0, 0), Z.ONE);
    for (int used = 0; used < n; ++used) {
      for (final Map.Entry<Pair<Integer, Integer>, Z> e : layers.get(used).entrySet()) {
        final int h = e.getKey().left();
        final int value = e.getKey().right();
        final int last = n - used;
        // The last descent returns to zero. Earlier descents must end at
        // or above their starting valley, so their down-length is <= up.
        final int k = statistic.update(value, h, last, h + last);
        counts[k] = counts[k].add(e.getValue());
        for (int up = 1; up < last; ++up) {
          final Map<Pair<Integer, Integer>, Z> target = layers.get(used + up);
          for (int down = 1; down <= up; ++down) {
            final int weight = statistic.update(value, h, up, down);
            target.merge(new Pair<>(h + up - down, weight), e.getValue(), Z::add);
          }
        }
      }
    }
    return counts;
  }

  @Override
  public Z next() {
    if (mColumn == mRow.length) {
      mRow = distribution(++mN, mStatistic);
      mColumn = mStatistic.mFirstColumn;
    }
    return mRow[mColumn++];
  }
}
