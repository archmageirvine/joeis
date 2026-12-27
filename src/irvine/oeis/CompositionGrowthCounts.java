package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Count compositions subject to the order or multiplicity of their parts.
 * @author Gregory Morse
 */
public final class CompositionGrowthCounts {

  private CompositionGrowthCounts() {
  }

  private static Z add(final Z a, final Z b) {
    return a == null ? b : a.add(b);
  }

  /**
   * Count restricted-growth compositions of the given weight by length.
   * @param n weight
   * @return counts from length 0 through length n
   */
  public static Z[] growthRow(final int n) {
    int bound = 0;
    while ((long) (bound + 1) * (bound + 2) / 2 <= n) {
      ++bound;
    }
    final Z[][][] words = new Z[n + 1][n + 1][bound + 1];
    words[0][0][0] = Z.ONE;
    for (int w = 0; w < n; ++w) {
      for (int len = 0; len <= w; ++len) {
        for (int m = 0; m <= bound; ++m) {
          final Z count = words[w][len][m];
          if (count != null) {
            for (int a = 1; a <= Math.min(m + 1, n - w); ++a) {
              final int k = Math.max(a, m);
              words[w + a][len + 1][k] = add(words[w + a][len + 1][k], count);
            }
          }
        }
      }
    }
    final Z[] row = new Z[n + 1];
    for (int k = 0; k <= n; ++k) {
      row[k] = sum(words[n][k]);
    }
    return row;
  }

  private static Z sum(final Z[] row) {
    Z total = Z.ZERO;
    for (final Z v : row) {
      if (v != null) {
        total = total.add(v);
      }
    }
    return total;
  }

  /**
   * Count all restricted-growth compositions of the given weight.
   * @param n weight
   * @return number of compositions
   */
  public static Z growth(final int n) {
    Z[] words = new Z[n + 1];
    Arrays.fill(words, Z.ZERO);
    words[0] = Z.ONE;
    Z total = n == 0 ? Z.ONE : Z.ZERO;
    // Introduce each new part once, then append any word over the parts
    // already introduced before introducing the next part.
    for (int k = 1; (long) k * (k + 1) / 2 <= n; ++k) {
      words = extend(words, k);
      total = total.add(words[n - (int) ((long) k * (k + 1) / 2)]);
    }
    return total;
  }

  private static Z[][] insert(final Z[][] words, final int part, final int low, final int high) {
    final int n = words.length - 1;
    final Z[][] next = new Z[n + 1][n + 1];
    for (int w = 0; w <= n; ++w) {
      for (int k = 0; k <= w; ++k) {
        if (words[w][k] != null) {
          for (int r = low; r <= Math.min(high, (n - w) / part); ++r) {
            final Z count = words[w][k].multiply(Binomial.binomial(k + r, r));
            next[w + r * part][k + r] = add(next[w + r * part][k + r], count);
          }
        }
      }
    }
    return next;
  }

  /**
   * Count nonempty compositions whose set of parts is an initial interval.
   * @param n weight
   * @return number of compositions
   */
  public static Z covers(final int n) {
    Z[][] words = new Z[n + 1][n + 1];
    words[0][0] = Z.ONE;
    Z total = Z.ZERO;
    for (int part = 1; (long) part * (part + 1) / 2 <= n; ++part) {
      words = insert(words, part, 1, n);
      total = total.add(sum(words[n]));
    }
    return total;
  }

  /**
   * Count compositions using each part at most twice.
   * @param n weight
   * @return number of compositions
   */
  public static Z twice(final int n) {
    Z[][] words = new Z[n + 1][n + 1];
    words[0][0] = Z.ONE;
    for (int part = 1; part <= n; ++part) {
      words = insert(words, part, 0, 2);
    }
    return sum(words[n]);
  }

  private static Z[] extend(final Z[] in, final int k) {
    final Z[] out = in.clone();
    for (int i = 1; i < in.length; ++i) {
      for (int p = 1; p <= Math.min(i, k); ++p) {
        out[i] = out[i].add(out[i - p]);
      }
    }
    return out;
  }

  /**
   * Count nonempty compositions with restricted growth from both ends.
   * @param n weight
   * @return number of compositions
   */
  public static Z reversible(final int n) {
    Z[] words = new Z[n + 1];
    Arrays.fill(words, Z.ZERO);
    words[0] = Z.ONE;
    Z total = Z.ZERO;
    // The first and last occurrences of each part are nested. If k occurs
    // once, it contributes no middle word. If it occurs twice or more,
    // separate its first and last occurrences by any word over 1 through k.
    for (int k = 1; (long) k * k <= n; ++k) {
      final Z[] middle = extend(words, k);
      total = total.add(words[n - k * k]);
      if ((long) k * (k + 1) <= n) {
        total = total.add(middle[n - k * (k + 1)]);
      }
      words = extend(middle, k);
    }
    return total;
  }
}
