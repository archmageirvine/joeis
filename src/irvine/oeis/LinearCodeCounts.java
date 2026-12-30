package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.MemoryFunction2;
import irvine.math.group.ProjectiveGeneralLinearCycleIndex;
import irvine.math.group.ProjectivePointCycles;
import irvine.math.polynomial.CycleIndex;
import irvine.math.polynomial.MultivariateMonomial;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Linear codes up to monomial equivalence without zero columns, optionally with parallel elements excluded.
 * @author Gregory Morse
 */
public final class LinearCodeCounts {

  private final int mQ;
  private final boolean mSimple;
  private final Map<Integer, Z[]> mCounts = new HashMap<>();

  /**
   * Select the allowed column multiplicities.
   * @param q field size
   * @param simple require distinct nonzero columns
   */
  public LinearCodeCounts(final int q, final boolean simple) {
    mQ = q;
    mSimple = simple;
  }

  // A fixed multiset has constant multiplicity on each cycle. For a set
  // the factor is (1+x^d)^c instead of (1-x^d)^(-c).
  private Z[] counts(final int rank, final int limit) {
    final boolean stock = mQ == 2 && rank <= 14;
    final CycleIndex index = stock ? ProjectiveGeneralLinearCycleIndex.cycleIndex(rank)
      : ProjectivePointCycles.cycleIndex(rank, mQ, limit);
    final Q[] sum = new Q[limit + 1];
    Arrays.fill(sum, Q.ZERO);
    for (final MultivariateMonomial term : index.values()) {
      final Z[] a = new Z[limit + 1];
      Arrays.fill(a, Z.ZERO);
      a[0] = Z.ONE;
      term.forEach((key, power) -> {
        final int d = key.right();
        if (d <= limit) {
          final Z c = power;
          for (int i = limit - d; i >= 0; --i) {
            if (!a[i].isZero()) {
              Z b = a[i];
              for (int j = 0, t = i + d; t <= limit && !b.isZero(); ++j, t += d) {
                b = b.multiply(c.add(mSimple ? -j : j)).divide(j + 1);
                a[t] = a[t].add(b);
              }
            }
          }
        }
      });
      for (int i = 0; i <= limit; ++i) {
        if (!a[i].isZero()) {
          sum[i] = sum[i].add(term.getCoefficient().multiply(a[i]));
        }
      }
    }
    return Arrays.stream(sum).map(Q::toZ).toArray(Z[]::new);
  }

  private Z cumulative(final int n, final int k) {
    if (k == 0) {
      return Z.ZERO;
    }
    Z[] row = mCounts.get(k);
    if (row == null || n >= row.length) {
      row = counts(k, 2 * n);
      mCounts.put(k, row);
    }
    return row[n];
  }

  /**
   * Count size n, rank k, by differencing orbits of rank at most k.
   * @param n number of elements
   * @param k rank
   * @return number of isomorphism classes
   */
  public Z count(final int n, final int k) {
    if (n == k) {
      return Z.ONE;
    }
    if (k < 1 || k > n) {
      return Z.ZERO;
    }
    if (n == k + 1) {
      // One circuit, of any allowed length.
      return Z.valueOf(n - (mSimple ? 2 : 1));
    }
    return cumulative(n, k).subtract(cumulative(n, k - 1));
  }

  // Coefficients of x d/dx log F(x,y), marking size and rank.
  private final MemoryFunction2<Integer, Z> mLog = new MemoryFunction2<>() {
    @Override
    protected Z compute(final Integer n, final Integer k) {
      Z res = count(n, k).multiply(n);
      for (int i = 1; i < n; ++i) {
        for (int j = 1; j <= i && j < k; ++j) {
          res = res.subtract(get(i, j).multiply(count(n - i, k - j)));
        }
      }
      return res;
    }
  };

  /**
   * Count indecomposable codes using unique decomposition into a multiset of components.
   * @param n number of elements
   * @param k rank
   * @return number of connected isomorphism classes
   */
  public Z connected(final int n, final int k) {
    if (k < 1 || k >= n) {
      return n == 1 && k == 1 ? Z.ONE : Z.ZERO;
    }
    // Duality preserves connectivity but need not preserve simplicity.
    if (!mSimple && k > n - k) {
      return connected(n, n - k);
    }
    Z res = mLog.get(n, k);
    for (int d = 2; d <= k; ++d) {
      if (n % d == 0 && k % d == 0) {
        res = res.subtract(connected(n / d, k / d).multiply(n / d));
      }
    }
    return res.divide(n);
  }
}
