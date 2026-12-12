package irvine.math.lattice;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts of rectangles not parallel to the axes in a square point grid.
 * @author Gregory Morse
 */
public final class GridDiagonalRectangles {

  private Z[] mValues = {Z.ZERO};
  private final SquareSpanSum mSum = new SquareSpanSum();

  private void extend(final int last) {
    final int first = mValues.length;
    final int previous = first - 1;
    final Z[] counts = new Z[last - previous];
    final Z[] spans = new Z[counts.length];
    Arrays.fill(counts, Z.ZERO);
    Arrays.fill(spans, Z.ZERO);
    // A primitive non-axis direction (a,b), a>=b>0, and perpendicular
    // legs of lengths h and k in primitive units produce spans
    // ah+bk and bh+ak. Reflections give two orientations unless a=b=1.
    for (int a = 1; a < last; ++a) {
      for (int b = 1; b <= a; ++b) {
        if (Functions.GCD.i(a, b) == 1) {
          final int weight = a == b ? 1 : 2;
          final int end = Math.min((last - b) / a, (last - a) / b);
          for (int h = 1; h <= end; ++h) {
            final int ah = a * h;
            final int bh = b * h;
            final int lo = Math.min((previous - ah) / b, (previous - bh) / a);
            final int hi = Math.min((last - ah) / b, (last - bh) / a);
            for (int k = Math.max(1, lo + 1); k <= hi; ++k) {
              final int r = ah + b * k;
              final int s = bh + a * k;
              final int i = Math.max(r, s) - first;
              counts[i] = counts[i].add(weight);
              spans[i] = spans[i].add((long) weight * Math.min(r, s));
            }
          }
        }
      }
    }
    mValues = Arrays.copyOf(mValues, Math.addExact(last, 1));
    for (int m = first; m <= last; ++m) {
      mValues[m] = mSum.add(m, counts[m - first], spans[m - first]);
    }
  }

  /**
   * Return the number of diagonal rectangles on a square grid.
   * @param n number of points on a side
   * @return the number of rectangles
   */
  public Z count(final long n) {
    final int span = Math.toIntExact(n - 1);
    if (span >= mValues.length) {
      extend(Math.toIntExact(Math.max(span, 3L * mValues.length / 2)));
    }
    return mValues[span];
  }
}
