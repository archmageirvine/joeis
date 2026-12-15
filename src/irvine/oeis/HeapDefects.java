package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Permutations of a binary heap with a specified number of parent-child defects.
 * @author Gregory Morse
 */
public class HeapDefects extends AbstractSequence {

  private final int mDefects;
  private final Map<Integer, Z[][]> mCache = new HashMap<>();
  private int mN;
  private int mK = 0;
  private Z[] mRow = null;

  /** Construct the full triangle. */
  public HeapDefects() {
    this(-1);
  }

  /**
   * Construct the sequence.
   * @param defects number of defects, or -1 for the triangle
   */
  public HeapDefects(final int defects) {
    super(Math.max(0, defects));
    mDefects = defects;
    mN = Math.max(0, defects);
    mCache.put(0, new Z[][] {{Z.ONE}});
  }

  // With independent uniform labels, let F(x) count a subtree with root at
  // most x, weighted by q per defect. Then F'(x) is the product over children
  // of q F_child(1) + (1-q) F_child(x). Store this last expression for each
  // subtree, scaled by its size factorial, in powers of y = (1-q)x and q.
  private Z[][] subtree(final int n, final boolean root) {
    final Z[][] known = mCache.get(n);
    if (known != null) {
      return known;
    }
    final int g = Functions.NEXT_POWER_OF_2.i(n) >>> 1;
    final int left = Math.min(g - 1, n - g / 2);
    final Z[][] a = subtree(left, false);
    final Z[][] b = subtree(n - 1 - left, false);
    final Z scale = Binomial.binomial(n - 1, left).multiply(n);
    final int limit = mDefects < 0 ? (root ? (n - 1) / 2 : n) : mDefects;
    final Z[][] res = new Z[n + 1][];
    for (int i = 0; i <= n; ++i) {
      res[i] = new Z[Math.min(n - i, limit) + 1];
      Arrays.fill(res[i], Z.ZERO);
    }
    for (int i = 0; i < a.length; ++i) {
      for (int j = 0; j < b.length; ++j) {
        final Z[] row = res[i + j + 1];
        for (int u = 0; u < a[i].length && u < row.length; ++u) {
          if (!a[i][u].isZero()) {
            for (int v = 0; v < b[j].length && u + v < row.length; ++v) {
              if (!b[j][v].isZero()) {
                row[u + v] = row[u + v].add(a[i][u].multiply(b[j][v]));
              }
            }
          }
        }
      }
    }
    // Integrate in y. The scaled coefficients are integers: each choice
    // of edges inside the root component gives a forest of ordered heaps.
    for (int i = n; i > 0; --i) {
      for (int k = 0; k < res[i].length; ++k) {
        res[i][k] = res[i][k].multiply(scale).divide(i);
      }
    }
    if (root) {
      return res;
    }
    final Z[] counts = evaluate(res);
    System.arraycopy(counts, 0, res[0], 1, counts.length - 1);
    mCache.put(n, res);
    return res;
  }

  // F(1) by Horner evaluation at y = 1-q, omitting the constant term
  // and dividing out the common factor 1-q.
  private Z[] evaluate(final Z[][] a) {
    final Z[] counts = new Z[a[0].length];
    Arrays.fill(counts, Z.ZERO);
    for (int i = a.length - 1; i > 0; --i) {
      for (int k = counts.length - 1; k > 0; --k) {
        counts[k] = counts[k].subtract(counts[k - 1]);
        if (k < a[i].length) {
          counts[k] = counts[k].add(a[i][k]);
        }
      }
      counts[0] = counts[0].add(a[i][0]);
    }
    return counts;
  }

  /**
   * Compute the first half of a row, or just the requested prefix.
   * @param n heap size
   * @return counts by number of defects
   */
  protected Z[] row(final int n) {
    return n == 0 ? new Z[] {Z.ONE} : evaluate(subtree(n, true));
  }

  @Override
  public Z next() {
    if (mDefects >= 0) {
      return row(mN++)[mDefects];
    }
    if (mK == 0) {
      mRow = row(mN);
    }
    // Complementing every label reverses all n-1 comparisons.
    final Z res = mRow[Math.min(mK, Math.max(0, mN - 1 - mK))];
    if (++mK >= mN) {
      ++mN;
      mK = 0;
    }
    return res;
  }
}
