package irvine.oeis.tree;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Unlabeled rooted trees with at most a specified number of identical children
 * at each vertex.
 * @author Gregory Morse
 */
public final class BoundedRootedTrees {

  private final long mPeriod;
  private final List<Z> mTrees = new ArrayList<>();
  private final List<Z> mDivisorSums = new ArrayList<>();
  private final List<Z> mDerivative = new ArrayList<>();

  /**
   * Construct the counter.
   * @param limit maximum multiplicity of each isomorphism type
   */
  public BoundedRootedTrees(final int limit) {
    mPeriod = limit + 1L;
    mTrees.add(Z.ZERO);
    mTrees.add(Z.ONE);
    mDivisorSums.add(Z.ZERO);
    mDerivative.add(Z.ZERO);
  }

  private void append() {
    final int n = mTrees.size() - 1;
    // R(x)/x = product_d ((1-x^((limit+1)*d))/(1-x^d))^R_d.
    // The logarithmic derivative, multiplied by x, is B(n)-p*B(n/p),
    // where B(n) is the sum of d*R_d over divisors d of n and p=limit+1.
    Z sum = Z.ZERO;
    for (int d = 1; d <= n / d; ++d) {
      if (n % d == 0) {
        sum = sum.add(mTrees.get(d).multiply(d));
        final int e = n / d;
        if (d != e) {
          sum = sum.add(mTrees.get(e).multiply(e));
        }
      }
    }
    mDivisorSums.add(sum);
    mDerivative.add(n % mPeriod == 0 ? sum.subtract(mDivisorSums.get((int) (n / mPeriod)).multiply(mPeriod)) : sum);
    Z total = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      total = total.add(mDerivative.get(k).multiply(mTrees.get(n + 1 - k)));
    }
    mTrees.add(total.divide(n));
  }

  /**
   * Count trees on n nodes.
   * @param n number of nodes
   * @return count of trees
   */
  public Z count(final long n) {
    final int index = Math.toIntExact(n);
    while (mTrees.size() <= index) {
      append();
    }
    return mTrees.get(index);
  }

  /**
   * Cache a counter per multiplicity limit.
   */
  public static final class Table {
    private final Map<Integer, BoundedRootedTrees> mCounters = new HashMap<>();

    /**
     * Count trees with a given size and bound.
     * @param n number of nodes
     * @param limit maximum multiplicity
     * @return count of trees
     */
    public Z count(final int n, final int limit) {
      if (n <= 1) {
        return Z.valueOf(n);
      }
      final int cap = limit >= n - 1 ? Integer.MAX_VALUE : limit;
      return mCounters.computeIfAbsent(cap, BoundedRootedTrees::new).count(n);
    }
  }
}
