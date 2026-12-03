package irvine.oeis;

import irvine.factor.util.PowerfulNumberUtils;
import irvine.factor.util.SquarefreeIntervalCounter;
import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.a000.A000225;
import irvine.oeis.a000.A000290;
import irvine.oeis.a001.A001694;
import irvine.oeis.a338.A338325;
import irvine.oeis.transform.AdjacentFilterSequence;
import irvine.oeis.transform.IntervalCountSequence;
import irvine.oeis.transform.RestrictedPrimeExponentSequence;
import junit.framework.TestCase;

/**
 * Check the sorted merge for powerful numbers against trial division.
 * @author Gregory Morse
 */
public class PowerfulFamiliesTest extends TestCase {

  private static boolean isPowerful(final int n) {
    int m = n;
    for (int p = 2; p * p <= m; ++p) {
      int e = 0;
      while (m % p == 0) {
        ++e;
        m /= p;
      }
      if (e == 1) {
        return false;
      }
    }
    return m == 1;
  }

  public void testPowerful() {
    final Sequence seq = new A001694();
    final Sequence fourthFree = new A338325();
    for (int n = 1; n <= 20000; ++n) {
      if (isPowerful(n)) {
        assertEquals(Z.valueOf(n), seq.next());
        boolean keep = true;
        for (long d = 2; d * d * d * d <= n; ++d) {
          if (n % (d * d * d * d) == 0) {
            keep = false;
            break;
          }
        }
        if (keep) {
          assertEquals(Z.valueOf(n), fourthFree.next());
        }
      }
    }
  }

  public void testDivisorArithmetic() {
    for (int n = 1; n <= 500; ++n) {
      int count = 0;
      int sum = 0;
      for (int d = 1; d <= n; ++d) {
        if (n % d == 0 && isPowerful(d)) {
          ++count;
          sum += d;
        }
      }
      assertEquals(Z.valueOf(count), PowerfulNumberUtils.countDivisors(Z.valueOf(n)));
      assertEquals(Z.valueOf(sum), PowerfulNumberUtils.sumDivisors(Z.valueOf(n)));
    }
  }

  public void testIntervalsAndOverlappingPairs() {
    final Sequence open = new IntervalCountSequence(1, new A000290().skip(1), new A000027(), false);
    final Sequence closed = new IntervalCountSequence(1, new A000290().skip(1), new A000027(), true);
    for (int n = 1; n <= 20; ++n) {
      assertEquals(Z.valueOf(2L * n), open.next());
      assertEquals(Z.valueOf(2L * n + 2), closed.next());
    }
    final Sequence pairs = new AdjacentFilterSequence(1, new A000027(), n -> n.mod(4) != 0);
    for (int n = 1; n <= 21; n += 4) {
      assertEquals(Z.valueOf(n), pairs.next());
      assertEquals(Z.valueOf(n + 1), pairs.next());
    }
  }

  public void testSquarefreeIntervals() {
    final SquarefreeIntervalCounter counter = new SquarefreeIntervalCounter();
    for (int n = 1; n < 100; ++n) {
      int count = 0;
      for (int k = n; k <= n + 69; ++k) {
        boolean squarefree = true;
        for (int d = 2; d * d <= k; ++d) {
          if (k % (d * d) == 0) {
            squarefree = false;
            break;
          }
        }
        if (squarefree) {
          ++count;
        }
      }
      assertEquals(Z.valueOf(count), counter.count(Z.valueOf(n), Z.valueOf(n + 69)));
    }
    assertEquals(Z.ZERO, counter.count(Z.TWO, Z.ONE));
  }

  public void testSparseExponents() {
    final Sequence seq = new RestrictedPrimeExponentSequence(1, new A000225().skip(2));
    for (int n = 1; n <= 20000; ++n) {
      int m = n;
      boolean admissible = true;
      for (int p = 2; p * p <= m; ++p) {
        int exponent = 0;
        while (m % p == 0) {
          m /= p;
          ++exponent;
        }
        if (exponent != 0 && (exponent < 3 || (exponent & (exponent + 1)) != 0)) {
          admissible = false;
          break;
        }
      }
      if (admissible && m == 1) {
        assertEquals(Z.valueOf(n), seq.next());
      }
    }
  }
}
