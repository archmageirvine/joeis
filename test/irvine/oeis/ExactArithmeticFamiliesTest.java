package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a007.A007416;
import irvine.oeis.a051.A051034;
import irvine.oeis.a099.A099383;
import irvine.oeis.a099.A099384;
import irvine.oeis.a099.A099385;
import irvine.oeis.a099.A099386;
import irvine.oeis.a099.A099387;
import junit.framework.TestCase;

/**
 * Test the arithmetic used by the minimal-number and prime-sum families.
 * @author Gregory Morse
 */
public class ExactArithmeticFamiliesTest extends TestCase {

  private static int[] divisorCounts(final int limit) {
    final int[] counts = new int[limit + 1];
    for (int d = 1; d <= limit; ++d) {
      for (int n = d; n <= limit; n += d) {
        ++counts[n];
      }
    }
    return counts;
  }

  public void testMinimalNumbers() {
    final A007416 seq = new A007416();
    final int[] counts = divisorCounts(50000);
    final boolean[] seen = new boolean[counts.length];
    int last = 0;
    for (int k = 1; k < counts.length; ++k) {
      if (!seen[counts[k]]) {
        seen[counts[k]] = true;
        last = k;
        assertEquals(Z.valueOf(k), seq.next());
      }
    }
    assertTrue(seq.next().compareTo(last) > 0);
  }

  public void testPartitions() {
    final int[] counts = divisorCounts(128);
    final boolean[] seen = new boolean[counts.length];
    final long[] ordinary = new long[counts.length];
    final long[] distinct = new long[counts.length];
    ordinary[0] = 1;
    distinct[0] = 1;
    for (int k = 1; k < counts.length; ++k) {
      if (!seen[counts[k]]) {
        seen[counts[k]] = true;
        for (int n = k; n < counts.length; ++n) {
          ordinary[n] += ordinary[n - k];
        }
        for (int n = counts.length - 1; n >= k; --n) {
          distinct[n] += distinct[n - k];
        }
      }
    }
    final A099383 a = new A099383();
    final A099384 b = new A099384();
    final A099385 c = new A099385();
    final A099386 d = new A099386();
    for (int n = 0; n < counts.length; ++n) {
      assertEquals(Z.valueOf(ordinary[n]), a.next());
      assertEquals(Z.valueOf(distinct[n]), b.next());
      if ((n & 1) == 0) {
        assertEquals(Z.valueOf(ordinary[n]), c.next());
        assertEquals(Z.valueOf(distinct[n]), d.next());
      }
    }
    final A099387 e = new A099387();
    assertEquals(Z.valueOf(4806), e.skip(10).next());
  }

  public void testMinimumPrimeCount() {
    final int[] counts = divisorCounts(300);
    final int[] needed = new int[counts.length];
    final A051034 seq = new A051034();
    needed[1] = counts.length;
    for (int n = 2; n < counts.length; ++n) {
      int min = counts.length;
      for (int p = 2; p <= n; ++p) {
        if (counts[p] == 2) {
          min = Math.min(min, 1 + needed[n - p]);
        }
      }
      needed[n] = min;
      assertEquals(Z.valueOf(min), seq.a(n));
      assertEquals(Z.valueOf(min), seq.next());
    }
  }
}
