package irvine.oeis.a211;

import java.util.Arrays;
import java.util.List;

import irvine.math.q.Q;
import junit.framework.TestCase;

/**
 * Check the distinct denominator sets and their reciprocal sums.
 * @author Gregory Morse
 */
public class A211118Test extends TestCase {

  public void testSolutions() {
    final List<long[]> solutions = A211118.solutions();
    assertEquals(17, solutions.size());
    long[] previous = null;
    for (final long[] terms : solutions) {
      assertEquals(11, terms.length);
      Q sum = Q.ZERO;
      long last = 1;
      for (final long t : terms) {
        assertTrue(t > last);
        last = t;
        sum = sum.add(new Q(1, t));
        long v = t;
        for (final int prime : new int[] {3, 5, 7}) {
          while (v % prime == 0) {
            v /= prime;
          }
        }
        assertEquals(1L, v);
      }
      assertEquals(Q.ONE, sum);
      if (previous != null) {
        assertTrue(Arrays.compare(previous, terms) < 0);
      }
      previous = terms;
    }
  }
}
