package irvine.oeis.a329;

import java.util.Arrays;

import irvine.math.MemoryFunction1;
import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.partition.IntegerPartition;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A329228 Triangle read by rows: T(n,k) is the number of digraphs on n unlabeled vertices such that every vertex has outdegree k, n &gt;= 1, 0 &lt;= k &lt; n.
 * @author Gregory Morse
 */
public class A329228 extends Triangle {
  protected static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);

  // The outgoing neighbors of a representative of a d-cycle form a set
  // fixed by the d-th power of the permutation. Exclude its loop.
  private Z[] choices(final int[] p, final int i, final int limit) {
    // Each coefficient counts subsets of at most 2*limit + 1 vertices.
    if (limit < 31) {
      final long[] counts = new long[limit + 1];
      counts[0] = 1;
      for (int j = 0; j < p.length; ++j) {
        final int g = Functions.GCD.i(p[i], p[j]);
        final int d = p[j] / g;
        for (int t = i == j ? 1 : 0; t < g; ++t) {
          for (int k = limit; k >= d; --k) {
            counts[k] += counts[k - d];
          }
        }
      }
      final Z[] res = new Z[limit + 1];
      for (int k = 0; k <= limit; ++k) {
        res[k] = Z.valueOf(counts[k]);
      }
      return res;
    }
    final Z[] counts = new Z[limit + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    for (int j = 0; j < p.length; ++j) {
      final int g = Functions.GCD.i(p[i], p[j]);
      final int d = p[j] / g;
      for (int t = i == j ? 1 : 0; t < g; ++t) {
        for (int k = limit; k >= d; --k) {
          counts[k] = counts[k].add(counts[k - d]);
        }
      }
    }
    return counts;
  }

  private final MemoryFunction1<Polynomial<Q>> mOutdegrees = new MemoryFunction1<>() {
    @Override
    protected Polynomial<Q> compute(final int n) {
      if (n == 0) {
        return RING.one();
      }
      final int limit = (n - 1) / 2;
      final IntegerPartition part = new IntegerPartition(n);
      final Z[] sum = new Z[limit + 1];
      Arrays.fill(sum, Z.ZERO);
      int[] p;
      while ((p = part.next()) != null) {
        final Z[] fixed = new Z[limit + 1];
        Arrays.fill(fixed, IntegerPartition.permCount(p));
        for (int i = 0; i < p.length; ) {
          final Z[] row = choices(p, i, limit);
          final int start = i++;
          while (i < p.length && p[i] == p[start]) {
            ++i;
          }
          for (int k = 1; k <= limit; ++k) {
            if (!fixed[k].isZero()) {
              fixed[k] = fixed[k].multiply(row[k].pow(i - start));
            }
          }
        }
        for (int k = 0; k <= limit; ++k) {
          sum[k] = sum[k].add(fixed[k]);
        }
      }
      final Polynomial<Q> res = RING.empty();
      for (int k = 0; k < n; ++k) {
        res.add(new Q(sum[Math.min(k, n - 1 - k)], Functions.FACTORIAL.z(n)));
      }
      return res;
    }
  };

  /** Construct the sequence. */
  public A329228() {
    setOffset(1);
  }

  protected Polynomial<Q> outdegrees(final int n) {
    return mOutdegrees.get(n);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return outdegrees(n + 1).coeff(k).toZ();
  }
}
