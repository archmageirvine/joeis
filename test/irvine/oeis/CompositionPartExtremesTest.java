package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartExtremes.Extremum;
import irvine.oeis.CompositionPartExtremes.Relation;
import junit.framework.TestCase;

/**
 * Exhaustive small-total tests against the cut-mask encoding of compositions.
 * @author Gregory Morse
 */
public class CompositionPartExtremesTest extends TestCase {

  private static int[] parts(final int n, final int mask) {
    final int[] parts = new int[1 + Integer.bitCount(mask)];
    int from = 0;
    int k = 0;
    for (int pos = 1; pos <= n; ++pos) {
      if (pos == n || (mask & (1 << (pos - 1))) != 0) {
        parts[k++] = pos - from;
        from = pos;
      }
    }
    return parts;
  }

  private static boolean coprime(final int a, final int b) {
    for (int d = 2; d <= Math.min(a, b); ++d) {
      if (a % d == 0 && b % d == 0) {
        return false;
      }
    }
    return true;
  }

  public void testMultiplicityAndArrays() {
    final CompositionPartExtremes counts = new CompositionPartExtremes();
    for (int n = 1; n <= 12; ++n) {
      final int[] minCounts = new int[n + 1];
      final int[] firstLargest = new int[n + 1];
      int oddMin = 0;
      int oddMax = 0;
      for (int mask = 0; mask < 1 << (n - 1); ++mask) {
        final int[] p = parts(n, mask);
        int lo = n;
        int hi = 1;
        for (final int value : p) {
          lo = Math.min(lo, value);
          hi = Math.max(hi, value);
        }
        ++minCounts[lo];
        if (p[0] == hi) {
          ++firstLargest[p.length];
        }
        int i = 0;
        int j = 0;
        for (final int part : p) {
          if (part == lo) {
            ++i;
          }
          if (part == hi) {
            ++j;
          }
        }
        oddMin += i & 1;
        oddMax += j & 1;
      }
      assertEquals(Z.valueOf(oddMin), counts.oddMultiplicity(n, true));
      assertEquals(Z.valueOf(oddMax), counts.oddMultiplicity(n, false));
      for (int k = 1; k <= n; ++k) {
        assertEquals(Z.valueOf(minCounts[k]), counts.minimum(n, k));
        assertEquals(Z.valueOf(firstLargest[k]), counts.firstLargest(n, k));
      }
    }
  }

  private static void addRelations(final int[] totals, final int length, final int part) {
    if (length % part == 0) {
      ++totals[0];
    }
    if (part % length == 0) {
      ++totals[1];
    }
    ++totals[coprime(length, part) ? 2 : 3];
  }

  public void testLengthConditions() {
    final CompositionPartExtremes counts = new CompositionPartExtremes();
    for (int n = 1; n <= 12; ++n) {
      final int[] loTotals = new int[4];
      final int[] hiTotals = new int[4];
      int allCoprime = 0;
      int allNotCoprime = 0;
      for (int mask = 0; mask < 1 << (n - 1); ++mask) {
        final int[] p = parts(n, mask);
        int lo = n;
        int hi = 1;
        for (final int value : p) {
          lo = Math.min(lo, value);
          hi = Math.max(hi, value);
        }
        addRelations(loTotals, p.length, lo);
        addRelations(hiTotals, p.length, hi);
        final int pairs = (coprime(lo, hi) ? 1 : 0) + (coprime(p.length, lo) ? 1 : 0) + (coprime(p.length, hi) ? 1 : 0);
        if (pairs == 3) {
          ++allCoprime;
        } else if (pairs == 0) {
          ++allNotCoprime;
        }
      }
      for (final Relation r : Relation.values()) {
        assertEquals(Z.valueOf(loTotals[r.ordinal()]), counts.byLength(n, Extremum.MINIMUM, r));
        assertEquals(Z.valueOf(hiTotals[r.ordinal()]), counts.byLength(n, Extremum.MAXIMUM, r));
      }
      assertEquals(Z.valueOf(allCoprime), counts.byLength(n, Extremum.BOTH, Relation.COPRIME));
      assertEquals(Z.valueOf(allNotCoprime), counts.byLength(n, Extremum.BOTH, Relation.NOT_COPRIME));
    }
  }
}
