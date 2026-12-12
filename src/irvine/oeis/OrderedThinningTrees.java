package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Counts ordered rooted trees with nonincreasing outdegrees along each limb.
 * @author Gregory Morse
 */
public final class OrderedThinningTrees {

  private final int mMaxDegree;
  private Z[][] mTrees = {{Z.ONE}};
  private Z[] mTotal = {Z.ONE};

  /** Construct the unrestricted counter. */
  public OrderedThinningTrees() {
    this(Integer.MAX_VALUE);
  }

  /**
   * Construct the counter with an outdegree bound.
   * @param maxDegree maximum outdegree anywhere in the tree
   */
  public OrderedThinningTrees(final int maxDegree) {
    mMaxDegree = maxDegree;
  }

  private void extend(final int last) {
    mTrees = new Z[last + 1][];
    for (int n = 0; n <= last; ++n) {
      mTrees[n] = new Z[Math.min(n, mMaxDegree) + 1];
      Arrays.fill(mTrees[n], Z.ZERO);
    }
    mTrees[0][0] = Z.ONE;
    final Z[] series = new Z[last + 1];
    Arrays.fill(series, Z.ZERO);
    series[0] = Z.ONE;
    for (int k = 1, limit = Math.min(last, mMaxDegree); k <= limit; ++k) {
      // V_k includes degrees up to k and is counted by edges. Attaching
      // k ordered children adds k edges: V_k = V_{k-1} + x^k W, W=V_k^k.
      final Z[] power = new Z[last - k + 1];
      power[0] = Z.ONE;
      mTrees[k][k] = Z.ONE;
      series[k] = series[k].add(1);
      for (int m = 1; m < power.length; ++m) {
        // Extract x^(m-1) from V_k*W'=k*V_k'*W. The required V_k
        // coefficients use only earlier W coefficients, since k>=1.
        Z sum = Z.ZERO;
        for (int j = 1; j <= m; ++j) {
          final long coefficient = (k + 1L) * j - m;
          if (coefficient != 0 && !series[j].isZero()) {
            sum = sum.add(series[j].multiply(power[m - j]).multiply(coefficient));
          }
        }
        final Z value = sum.divide(m);
        power[m] = value;
        mTrees[m + k][k] = value;
        series[m + k] = series[m + k].add(value);
      }
    }
    mTotal = series;
  }

  private void ensure(final int n) {
    if (n >= mTrees.length) {
      extend(Math.toIntExact(Math.max(n, 3L * mTrees.length / 2)));
    }
  }

  /**
   * Return the number of ordered trees of a given root degree.
   * @param n number of edges
   * @param k root outdegree
   * @return the number of trees
   */
  public Z count(final int n, final int k) {
    if (k < 0 || k > n || k > mMaxDegree) {
      return Z.ZERO;
    }
    ensure(n);
    return mTrees[n][k];
  }

  /**
   * Return the number of ordered trees of any root degree.
   * @param n number of edges
   * @return the number of trees
   */
  public Z total(final long n) {
    final int size = Math.toIntExact(n);
    ensure(size);
    return mTotal[size];
  }
}
