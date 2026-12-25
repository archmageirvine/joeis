package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Labeled early-confluent preorder counts, indexed by maximum successor-set size.
 * @author Gregory Morse
 */
public final class EarlyConfluentCounts {

  private final List<Z[]> mForest = new ArrayList<>();
  private final List<Z[]> mComponent = new ArrayList<>();
  private final List<Z[]> mBinomial = new ArrayList<>();

  private static Z[] row(final List<Z[]> cache, final int n) {
    while (cache.size() <= n) {
      cache.add(new Z[cache.size() + 1]);
    }
    return cache.get(n);
  }

  private Z[] binomial(final int n) {
    while (mBinomial.size() <= n) {
      final int k = mBinomial.size();
      final Z[] line = new Z[k + 1];
      line[0] = Z.ONE;
      line[k] = Z.ONE;
      if (k > 0) {
        final Z[] prev = mBinomial.get(k - 1);
        for (int j = 1; j < k; ++j) {
          line[j] = prev[j - 1].add(prev[j]);
        }
      }
      mBinomial.add(line);
    }
    return mBinomial.get(n);
  }

  private Z connected(final int n, final int bound) {
    final int k = Math.min(n, bound);
    final Z[] row = row(mComponent, n);
    if (row[k] == null) {
      // Choose the labels of the top equivalence class of the component.
      final Z[] b = binomial(n);
      Z total = Z.ZERO;
      for (int j = 1; j <= k; ++j) {
        total = total.add(b[j].multiply(cumulative(n - j, k - j)));
      }
      row[k] = total;
    }
    return row[k];
  }

  private Z cumulative(final int n, final int bound) {
    if (n == 0) {
      return Z.ONE;
    }
    final int k = Math.min(n, bound);
    if (k == 0) {
      return Z.ZERO;
    }
    final Z[] row = row(mForest, n);
    if (row[k] == null) {
      // Select the connected component containing one distinguished label.
      final Z[] b = binomial(n - 1);
      Z total = Z.ZERO;
      for (int j = 1; j <= n; ++j) {
        total = total.add(b[j - 1].multiply(connected(j, k)).multiply(cumulative(n - j, k)));
      }
      row[k] = total;
    }
    return row[k];
  }

  /**
   * Count relations whose maximum successor-set size is exactly k.
   * @param n number of labels
   * @param k maximum successor-set size
   * @return the number of relations
   */
  public Z exact(final int n, final int k) {
    return k == 0 ? cumulative(n, 0) : cumulative(n, k).subtract(cumulative(n, k - 1));
  }
}
