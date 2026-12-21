package irvine.oeis.triangle;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Colored partitions using every color of a prescribed palette.
 * @author Gregory Morse
 */
public class ColorPatternTriangle extends LambdaTable {

  /** Color choices for repeated parts of size i. */
  public enum Pattern {
    /** One weakly increasing word for the entire block. */
    BLOCK,
    /** One strictly increasing word for the entire block. */
    STRICT_BLOCK,
    /** Distinct weakly increasing words, in order. */
    ORDERED,
    /** Distinct weakly increasing words, unordered. */
    DISTINCT,
    /** Distinct strictly increasing words, unordered. */
    STRICT_DISTINCT,
    /** A multiset of strictly increasing words. */
    MULTISET,
    /** A weakly increasing word per block of a labeled set partition. */
    SET
  }

  private final Map<Integer, Z[]> mCache = new HashMap<>();
  private final Pattern mPattern;

  private static int limit(final Pattern pattern, final int k) {
    if (pattern == Pattern.STRICT_DISTINCT) {
      return k == 0 ? 0 : k >= 28 ? Integer.MAX_VALUE : k << (k - 1);
    }
    if (pattern == Pattern.STRICT_BLOCK) {
      long sum = 0;
      for (int i = 1; i <= k; ++i) {
        sum += k / i * i;
      }
      return (int) Math.min(Integer.MAX_VALUE, sum);
    }
    return Integer.MAX_VALUE;
  }

  private static int first(final Pattern pattern, final int n) {
    int k = 0;
    while (limit(pattern, k) < n) {
      ++k;
    }
    return k;
  }

  /**
   * Construct the nonzero range of a bounded triangle or a full ordinary triangle.
   * @param pattern pattern type
   * @param transpose read by columns instead of rows for bounded triangles
   */
  protected ColorPatternTriangle(final Pattern pattern, final boolean transpose) {
    super(0, 0, n -> transpose ? new Integer[] {n, limit(pattern, n)} : new Integer[] {first(pattern, n), n}, null);
    mPattern = pattern;
    mLambda = transpose ? (k, n) -> exact(n, k) : this::exact;
  }

  private Z[] coefficients(final int k, final int n, final Z[] previous) {
    final Z[] a = new Z[n + 1];
    Arrays.fill(a, Z.ZERO);
    a[0] = Z.ONE;
    final int start = previous == null ? 1 : previous.length;
    if (previous != null) {
      System.arraycopy(previous, 0, a, 0, start);
    }
    final Z[] words = new Z[n + 1];
    words[0] = Z.ONE;
    for (int i = 1; i <= n; ++i) {
      words[i] = words[i - 1].multiply(k + i - 1L).divide(i);
    }
    if (mPattern == Pattern.SET) {
      // Select the block containing the least label.
      for (int m = start; m <= n; ++m) {
        Z choose = Z.ONE;
        for (int j = 1; j <= m; ++j) {
          a[m] = a[m].add(a[m - j].multiply(choose).multiply(words[j]));
          choose = choose.multiply(m - j).divide(j);
        }
      }
      return a;
    }
    // Coefficients of x F'(x)/F(x) add across part sizes.
    final Z[] log = new Z[n + 1];
    Arrays.fill(log, Z.ZERO);
    for (int i = 1; i <= n; ++i) {
      if ((mPattern == Pattern.ORDERED && k == 1) || mPattern == Pattern.DISTINCT || mPattern == Pattern.STRICT_DISTINCT || mPattern == Pattern.MULTISET) {
        final Z w = (mPattern == Pattern.DISTINCT || mPattern == Pattern.ORDERED ? words[i] : Binomial.binomial(k, i)).multiply(i);
        for (int j = 1; j <= n / i; ++j) {
          log[i * j] = log[i * j].add(mPattern == Pattern.MULTISET || (j & 1) != 0 ? w : w.negate());
        }
      } else {
        final int max = n / i;
        final Z[] f = new Z[max + 1];
        final Z[] b = new Z[max + 1];
        f[0] = Z.ONE;
        for (int j = 1; j <= max; ++j) {
          if (mPattern == Pattern.ORDERED) {
            f[j] = f[j - 1].multiply(words[i].subtract(j - 1));
          } else {
            f[j] = mPattern == Pattern.BLOCK ? words[i * j] : Binomial.binomial(k, i * j);
          }
          b[j] = f[j].multiply(i * j);
          for (int h = j - 1; h > 0 && !f[j - h].isZero(); --h) {
            b[j] = b[j].subtract(b[h].multiply(f[j - h]));
          }
          log[i * j] = log[i * j].add(b[j]);
        }
      }
    }
    for (int m = start; m <= n; ++m) {
      for (int j = 1; j <= m; ++j) {
        a[m] = a[m].add(a[m - j].multiply(log[j]));
      }
      a[m] = a[m].divide(m);
    }
    return a;
  }

  private Z exact(final int n, final int k) {
    Z sum = Z.ZERO;
    Z choose = Z.ONE;
    for (int j = 0; j <= k; ++j) {
      final int max = limit(mPattern, j);
      if ((j != 0 || n == 0) && n <= max) {
        Z[] a = mCache.get(j);
        if (a == null || a.length <= n) {
          a = coefficients(j, Math.min(max, n + n / 4), a);
          mCache.put(j, a);
        }
        final Z term = a[n].multiply(choose);
        sum = ((k - j) & 1) == 0 ? sum.add(term) : sum.subtract(term);
      }
      choose = choose.multiply(k - j).divide(j + 1);
    }
    return sum;
  }
}
