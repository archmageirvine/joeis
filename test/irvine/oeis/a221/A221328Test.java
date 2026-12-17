package irvine.oeis.a221;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import irvine.oeis.array.BoundedGridOccupancies;
import junit.framework.TestCase;

/**
 * Count distinct occupancy grids directly on small rectangles.
 * @author Gregory Morse
 */
public class A221328Test extends TestCase {

  private void visit(final Set<String> seen, final int[] a, final int k, final int i, final boolean vertical, final boolean skew) {
    if (i == a.length) {
      seen.add(Arrays.toString(a));
      return;
    }
    for (int j = 0; j < a.length; ++j) {
      final int dr = j / k - i / k;
      final int dc = j % k - i % k;
      if (Math.abs(dc) <= 1 && (dr == 0 || (skew && dr == -dc) || (vertical && dc == 0 && Math.abs(dr) == 1)) && a[j] < 2) {
        ++a[j];
        visit(seen, a, k, i + 1, vertical, skew);
        --a[j];
      }
    }
  }

  private void check(final BoundedGridOccupancies seq, final boolean vertical, final boolean skew) {
    for (int n = 1; n <= 4; ++n) {
      for (int k = 1; n * k <= 8; ++k) {
        final Set<String> seen = new HashSet<>();
        visit(seen, new int[n * k], k, 0, vertical, skew);
        assertEquals(seen.size(), seq.matrixElement(n, k).intValueExact());
      }
    }
  }

  public void testSmall() {
    check(new A221328(), false, true);
    check(new A221303(), true, false);
    check(new A221378(), true, true);
  }
}
