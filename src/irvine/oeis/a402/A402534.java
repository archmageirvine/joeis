package irvine.oeis.a402;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402534 Number of billiard (light) paths in a regular hexagon from a fixed corner to a corner, meeting no corner in between, with exactly n reflections.
 * @author Sean A. Irvine
 */
public class A402534 extends Sequence0 {

  private final List<Z> mCounts = new ArrayList<>();
  private int mN = -1;
  private int mBound = 0;

  private static boolean center(final long u, final long v) {
    return Math.floorMod(u - v, 3) == 0;
  }

  private static boolean valid(final int du, final int dv, final int g) {
    for (int j = 1; j < g; ++j) {
      if (!center(1L + (long) du * j / g, (long) dv * j / g)) {
        return false;
      }
    }
    return true;
  }

  private static int crossings(final int du, final int dv) {
    int n = 0;
    final int[][] ab = {{1, 0}, {0, 1}, {1, 1}};
    final int[][] al = {{0, 1}, {1, 0}, {1, 0}};
    for (int i = 0; i < 3; ++i) {
      final int a = ab[i][0];
      final int b = ab[i][1];
      final int c = al[i][0];
      final int d = al[i][1];
      final int df = a * du + b * dv;
      final int lo = Math.min(a, a + df);
      final int hi = Math.max(a, a + df);
      final int det = a * d - b * c;

      for (int k = lo + 1; k < hi; ++k) {
        final long sNum = (long) c * df + (long) (k - a) * ((long) c * du + (long) d * dv);
        final long sDen = df;
        final long num = sDen < 0 ? -sNum : sNum;
        final long den = Math.abs(sDen);
        if (num % den == 0) {
          continue;
        }
        final long sf = Math.floorDiv(num, den);
        final long u1 = (long) k * d - (long) b * sf;
        final long v1 = (long) a * sf - (long) k * c;
        final long u2 = (long) k * d - (long) b * (sf + 1);
        final long v2 = (long) a * (sf + 1) - (long) k * c;

        // det is always +1 or -1 for these three families.
        final long x1 = u1 / det;
        final long y1 = v1 / det;
        final long x2 = u2 / det;
        final long y2 = v2 / det;
        if (!center(x1, y1) && !center(x2, y2)) {
          ++n;
        }
      }
    }
    return n;
  }

  private void increment(final int n) {
    while (mCounts.size() <= n) {
      mCounts.add(Z.ZERO);
    }
    mCounts.set(n, mCounts.get(n).add(Z.ONE));
  }

  private void process(final int du, final int dv) {
    if (dv >= -du || center(1L + du, dv)) {
      return;
    }
    final int g = Math.abs(Functions.GCD.i(du, dv));
    if (!valid(du, dv, g)) {
      return;
    }
    increment(crossings(du, dv));
  }

  /**
   * Process the newly added boundary of the search region.
   */
  private void expand() {
    ++mBound;
    // New boundary with du = -mBound.
    for (int dv = -mBound; dv < mBound; ++dv) {
      process(-mBound, dv);
    }
    // New boundary with dv = -mBound.
    for (int du = -mBound + 1; du < 0; ++du) {
      process(du, -mBound);
    }
  }

  @Override
  public Z next() {
    ++mN;
    final int requiredBound = 3 * (mN + 1);
    while (mBound < requiredBound) {
      expand();
    }
    return mN < mCounts.size() ? mCounts.get(mN) : Z.ZERO;
  }
}
