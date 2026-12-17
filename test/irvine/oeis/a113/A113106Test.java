package irvine.oeis.a113;

import irvine.oeis.Sequence;
import irvine.oeis.triangle.TriangleSelector;
import junit.framework.TestCase;

/**
 * Check tournament counts against the defining inequalities.
 * @author Gregory Morse
 */
public class A113106Test extends TestCase {

  private long count(final int n, final int t, final int k) {
    if (n <= 1) {
      return 1;
    }
    long total = 0;
    for (int i = t + k - 1; i <= k * t; i += k - 1) {
      total += count(n - 1, i, k);
    }
    return total;
  }

  private void check(final Sequence seq, final int k, final int first) {
    for (int n = 0; n <= 4; ++n) {
      assertEquals(count(n + 1, first, k), seq.next().longValueExact());
    }
  }

  public void testCounts() {
    check(new A113077(), 2, 3);
    check(new A113078(), 2, 4);
    check(new A113079(), 2, 5);
    check(new TriangleSelector(0, new A113099(), 0, j -> new int[] {j, 0}), 4, 3);
    check(new TriangleSelector(0, new A113106(), 0, j -> new int[] {j, 0}), 5, 1);
    check(new TriangleSelector(0, new A113108(), 0, j -> new int[] {j, 0}), 5, 2);
    check(new TriangleSelector(0, new A113110(), 0, j -> new int[] {j, 0}), 5, 3);
    check(new TriangleSelector(0, new A113112(), 0, j -> new int[] {j, 0}), 5, 4);
  }
}
