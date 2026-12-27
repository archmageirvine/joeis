package irvine.oeis.a318;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.a052.A052107;

/**
 * A318795 Array read by antidiagonals: T(n,k) is the number of inequivalent nonnegative integer n X n matrices with sum of elements equal to k, under row and column permutations.
 * @author Sean A. Irvine
 */
public class A318795 extends A052107 {

  /** Construct the sequence. */
  public A318795() {
    this(1);
  }

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A318795(final int offset) {
    super(offset);
  }

  // After Andrew Howroyd

  private final Map<Long, Z[]> mCounts = new HashMap<>();
  private int mN = 0;
  private int mM = 0;

  private Z[] zeros(final int k) {
    final Z[] counts = new Z[k + 1];
    Arrays.fill(counts, Z.ZERO);
    return counts;
  }

  // The product of cycles of lengths u and v splits into gcd(u,v) orbits.
  private void fixed(final int[] p, final int t, final int k, final Z[] counts, final int scale) {
    for (final int v : p) {
      final int g = Functions.GCD.i(t, v);
      final int length = v / g * scale;
      for (int i = 0; i < g; ++i) {
        for (int j = length; j <= k; ++j) {
          counts[j] = counts[j].add(counts[j - length]);
        }
      }
    }
  }

  private Z[] small(final int m, final int n, final int k) {
    final Z[] res = zeros(k);
    final IntegerPartition rows = new IntegerPartition(m);
    int[] p;
    while ((p = rows.next()) != null) {
      final IntegerPartition columns = new IntegerPartition(n);
      int[] q;
      while ((q = columns.next()) != null) {
        final Z[] counts = zeros(k);
        counts[0] = Z.ONE;
        for (final int t : q) {
          fixed(p, t, k, counts, t);
        }
        final Z weight = IntegerPartition.permCount(p).multiply(IntegerPartition.permCount(q));
        for (int j = 0; j <= k; ++j) {
          res[j] = res[j].add(counts[j].multiply(weight));
        }
      }
    }
    final Z scale = Functions.FACTORIAL.z(m).multiply(Functions.FACTORIAL.z(n));
    for (int j = 0; j <= k; ++j) {
      res[j] = res[j].divide(scale);
    }
    return res;
  }

  private Z[] large(final int m, final int n, final int k) {
    final Z[] res = zeros(k);
    final IntegerPartition parts = new IntegerPartition(m);
    int[] p;
    while ((p = parts.next()) != null) {
      final Z weight = IntegerPartition.permCount(p);
      final Z[][] f = new Z[n + 1][];
      final Z[][] g = new Z[n + 1][];
      g[0] = zeros(k);
      g[0][0] = Z.ONE;
      // Average over the column permutations by the cycle index recurrence.
      // g[i][j] counts multisets of i nonzero columns of total weight j.
      for (int i = 1; i <= n; ++i) {
        final Z[] v = zeros(k / i);
        v[0] = Z.ONE;
        fixed(p, i, k / i, v, 1);
        f[i] = v;
        final Z[] row = zeros(k);
        for (int t = 1; t <= i; ++t) {
          for (int r = 1; r * t <= k - i + t; ++r) {
            final Z factor = f[t][r];
            if (!factor.isZero()) {
              for (int j = i - t; j <= (i == t ? 0 : k - r * t); ++j) {
                if (!g[i - t][j].isZero()) {
                  row[j + r * t] = row[j + r * t].add(g[i - t][j].multiply(factor));
                }
              }
            }
          }
        }
        for (int j = i; j <= k; ++j) {
          row[j] = row[j].divide(i);
          res[j] = res[j].add(row[j].multiply(weight));
        }
        g[i] = row;
      }
    }
    final Z scale = Functions.FACTORIAL.z(m);
    res[0] = Z.ONE;
    for (int j = 1; j <= k; ++j) {
      res[j] = res[j].divide(scale);
    }
    return res;
  }

  protected Z m(final int rows, final int columns, final int k) {
    if (k == 0) {
      return Z.ONE;
    }
    // Zero rows and columns are indistinguishable and can be dropped.
    final int m = Math.min(k, Math.min(rows, columns));
    final int n = Math.min(k, Math.max(rows, columns));
    final long key = ((long) m << 32) + n;
    Z[] values = mCounts.get(key);
    if (values == null || values.length <= k) {
      values = n <= 8 ? small(m, n, k + k / 2) : large(m, n, k + 4);
      mCounts.put(key, values);
    }
    return values[k];
  }

  @Override
  public Z next() {
    if (--mM < 1) {
      mM = ++mN;
    }
    return m(mN - mM + 1, mN - mM + 1, mM);
  }
}
