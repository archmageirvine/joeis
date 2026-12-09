package irvine.oeis.triangle;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a181.A181297;
import irvine.oeis.a181.A181299;
import irvine.oeis.a181.A181338;
import irvine.oeis.a181.A181339;
import irvine.oeis.a181.A181365;
import irvine.oeis.a181.A181366;
import irvine.oeis.a275.A275079;
import irvine.oeis.a275.A275080;
import junit.framework.TestCase;

/**
 * Literal enumeration of matrix compositions and their statistics.
 * @author Gregory Morse
 */
public class BivariateCompositionFamiliesTest extends TestCase {

  private static void counts(final int left, final int even, final int equal,
                             final int min, final int max, final int[][] hist) {
    if (left == 0) {
      ++hist[0][even];
      ++hist[1][equal];
      ++hist[2][min];
      ++hist[3][max];
      return;
    }
    for (int i = 0; i <= left; ++i) {
      for (int j = i == 0 ? 1 : 0; j <= left - i; ++j) {
        counts(left - i - j, even + 2 - (i & 1) - (j & 1), equal + (i == j ? 1 : 0),
          Math.min(min, Math.min(i, j)), Math.max(max, Math.max(i, j)), hist);
      }
    }
  }

  private static int[][] counts(final int n) {
    final int[][] hist = new int[4][n + 1];
    counts(n, 0, 0, n, 0, hist);
    return hist;
  }

  public void testShortenedAndRegularRows() {
    final Sequence even = new A181297();
    final Sequence equal = new A181299();
    for (int n = 0; n <= 6; ++n) {
      final int[][] hist = counts(n);
      for (int k = 0; k <= n; ++k) {
        assertEquals(Z.valueOf(hist[0][k]), even.next());
        if (k <= n / 2) {
          assertEquals(Z.valueOf(hist[1][k]), equal.next());
        }
      }
    }
  }

  public void testExtrema() {
    final Sequence maxima = new A181338();
    final Sequence minima = new A181365();
    final Sequence maximumSum = new A181339();
    final Sequence minimumSum = new A181366();
    for (int n = 1; n <= 6; ++n) {
      final int[][] hist = counts(n);
      long maxSum = 0;
      long minSum = 0;
      for (int k = 0; k <= n; ++k) {
        if (k > 0) {
          assertEquals(Z.valueOf(hist[3][k]), maxima.next());
          maxSum += (long) k * hist[3][k];
        }
        if (k <= n / 2) {
          assertEquals(Z.valueOf(hist[2][k]), minima.next());
          minSum += (long) k * hist[2][k];
        }
      }
      assertEquals(Z.valueOf(maxSum), maximumSum.next());
      assertEquals(Z.valueOf(minSum), minimumSum.next());
    }
  }

  private static long carlitz(final int left, final int previousTop, final int previousBottom) {
    if (left == 0) {
      return 1;
    }
    long count = 0;
    for (int i = 0; i <= left; ++i) {
      for (int j = i == 0 ? 1 : 0; j <= left - i; ++j) {
        if (i != previousTop || j != previousBottom) {
          count += carlitz(left - i - j, i, j);
        }
      }
    }
    return count;
  }

  public void testCarlitzPairs() {
    final Sequence seq = new A275079();
    for (int n = 0; n <= 8; ++n) {
      assertEquals(Z.valueOf(carlitz(n, 0, 0)), seq.next());
    }
  }

  public void testNonzeroRows() {
    final A275080 table = new A275080();
    final Sequence pairs = new A275079();
    pairs.next();
    for (int n = 1; n <= 6; ++n) {
      // The discarded matrices have one active row, with two choices.
      final Z missing = Binomial.binomial(2, 1).multiply(table.get(n, 1));
      assertEquals(pairs.next(), table.get(n, 2).add(missing));
    }
  }
}
