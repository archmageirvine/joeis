package irvine.oeis.a403;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403080 Triangle read by rows: T(n,k) is the number of perfect matchings in the 2n X 2n grid graph with the diagonal edges from (i,j) to (i+1,j+1) added that use exactly 2k diagonal edges, 0 &lt;= k &lt;= n*(n-1).
 * @author Sean A. Irvine
 */
public class A403080 extends Sequence0 {

  // After Dawid Ry&#x142;ko

  private int mN = -1;
  private int mPos;
  private Z[] mRow;

  /**
   * Add a polynomial to a destination state, with a degree shift.
   * @param dest destination map
   * @param mask destination state
   * @param poly source polynomial
   * @param shift degree shift
   * @param max maximum degree retained
   */
  private static void add(final Map<Long, Z[]> dest, final long mask, final Z[] poly, final int shift, final int max) {
    final Z[] p = dest.computeIfAbsent(mask, k -> new Z[max + 1]);
    for (int j = 0; j + shift <= max; ++j) {
      if (poly[j] != null) {
        final int k = j + shift;
        p[k] = p[k] == null ? poly[j] : p[k].add(poly[j]);
      }
    }
  }

  /**
   * Compute the matching polynomial for an h X w board.
   * @param h height
   * @param w width
   * @param maxDegree maximum degree to calculate
   * @return polynomial coefficients
   */
  private static Z[] matchingPolynomial(final int h, final int w, final int maxDegree) {
    if (h == 0 || w == 0) {
      return new Z[] {Z.ONE};
    }
    Map<Long, Z[]> v = new HashMap<>();
    final Z[] initial = new Z[maxDegree + 1];
    initial[0] = Z.ONE;
    v.put(0L, initial);
    for (int p = 0; p < h * w; ++p) {
      final int r = p / w;
      final int c = p % w;
      final Map<Long, Z[]> u = new HashMap<>();
      for (final Map.Entry<Long, Z[]> entry : v.entrySet()) {
        final long s = entry.getKey();
        final Z[] poly = entry.getValue();
        if ((s & 1L) != 0) {
          // Current cell is already occupied.
          add(u, s >>> 1, poly, 0, maxDegree);
        } else {
          // Horizontal edge.
          if (c + 1 < w && (s & (1L << 1)) == 0) {
            add(u, (s | (1L << 1)) >>> 1, poly, 0, maxDegree);
          }
          // Vertical edge.
          if (r + 1 < h && (s & (1L << w)) == 0) {
            add(u, (s | (1L << w)) >>> 1, poly, 0, maxDegree);
          }
          // Diagonal edge (contributes one factor of x).
          if (r + 1 < h && c + 1 < w
            && (s & (1L << (w + 1))) == 0) {
            add(u, (s | (1L << (w + 1))) >>> 1,
              poly, 1, maxDegree);
          }
        }
      }
      v = u;
    }
    final Z[] result = v.get(0L);
    return result == null ? new Z[maxDegree + 1] : result;
  }

  /**
   * Compute row n.
   * @param n row number
   * @return row coefficients
   */
  private static Z[] row(final int n) {
    final int maxDegree = 2 * n * (n - 1);
    final Z[] poly = matchingPolynomial(2 * n, 2 * n, maxDegree);
    final Z[] result = new Z[n * (n - 1) + 1];
    for (int k = 0; k < result.length; ++k) {
      result[k] = poly[2 * k] == null ? Z.ZERO : poly[2 * k];
    }
    return result;
  }

  @Override
  public Z next() {
    if (mRow == null || mPos >= mRow.length) {
      ++mN;
      mRow = row(mN);
      mPos = 0;
    }
    return mRow[mPos++];
  }
}
