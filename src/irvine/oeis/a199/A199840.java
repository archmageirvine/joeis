package irvine.oeis.a199;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A199840 Triangle read by rows: T(n,k) is the number of 2-multigraphs on n nodes having exactly k edges, with n &gt;= 1 and 0 &lt;= k &lt;= n*(n-1).
 * @author Gregory Morse
 */
public class A199840 extends Sequence1 {

  private Z[] mRow = new Z[0];
  private int mN = 0;
  private int mK = 0;

  private static void multiply(final Z[] v, final int step, final boolean doubled) {
    for (int j = v.length - 1; j >= step; --j) {
      v[j] = v[j].add(v[j - step]);
      if (doubled && j >= 2 * step) {
        v[j] = v[j].add(v[j - 2 * step]);
      }
    }
  }

  /**
   * Count unlabeled loopless graphs by number of edges, allowing at most one
   * or two copies of each edge.
   * @param n number of vertices
   * @param degree maximum number of edges to retain
   * @param doubled allow double edges
   * @return counts from zero through the requested degree
   */
  public static Z[] counts(final int n, final int degree, final boolean doubled) {
    final Z[] sum = new Z[degree + 1];
    final Z[] v = new Z[degree + 1];
    Arrays.fill(sum, Z.ZERO);
    final IntegerPartition partitions = new IntegerPartition(n);
    int[] p;
    while ((p = partitions.next()) != null) {
      Arrays.fill(v, Z.ZERO);
      v[0] = IntegerPartition.permCount(p);
      for (int i = 0; i < p.length; ++i) {
        // Pairs inside a cycle have full orbit length except for diameters.
        final int r = p[i];
        for (int h = 1; 2 * h < r; ++h) {
          multiply(v, r, doubled);
        }
        if ((r & 1) == 0) {
          multiply(v, r / 2, doubled);
        }
        for (int j = 0; j < i; ++j) {
          final int g = Functions.GCD.i(r, p[j]);
          for (int h = 0; h < g; ++h) {
            multiply(v, r / g * p[j], doubled);
          }
        }
      }
      for (int j = 0; j <= degree; ++j) {
        sum[j] = sum[j].add(v[j]);
      }
    }
    final Z order = Functions.FACTORIAL.z(n);
    for (int j = 0; j <= degree; ++j) {
      sum[j] = sum[j].divide(order);
    }
    return sum;
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      ++mN;
      mRow = counts(mN, mN * (mN - 1), true);
      mK = 0;
    }
    return mRow[mK++];
  }
}
