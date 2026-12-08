package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.oeis.a347.A347113;
import irvine.oeis.a347.A347306;
import junit.framework.TestCase;

/**
 * Test the greedy least-unused-value rule and its inverse.
 * @author Gregory Morse
 */
public class OlsonPermutationTest extends TestCase {

  public void testGreedy() {
    final Sequence seq = new A347113();
    final Set<Long> used = new HashSet<>();
    long k = seq.next().longValueExact();
    assertEquals(1L, k);
    used.add(k);
    for (int n = 1; n < 2000; ++n) {
      final long j = k + 1;
      k = 1;
      while (k == j || used.contains(k) || Functions.GCD.l(k, j) == 1) {
        ++k;
      }
      assertEquals(k, seq.next().longValueExact());
      assertTrue(used.add(k));
    }
  }

  public void testInverse() {
    final Sequence inverse = new A347306();
    final Sequence source = new A347113();
    final long[] first = new long[10001];
    for (int k = 1; k < first.length; ++k) {
      first[k] = source.next().longValueExact();
    }
    for (long n = 1; n <= 2000; ++n) {
      assertEquals(n, first[inverse.next().intValueExact()]);
    }
  }
}
