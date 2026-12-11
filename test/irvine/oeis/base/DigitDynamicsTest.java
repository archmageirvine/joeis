package irvine.oeis.base;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a001.A001273;
import irvine.oeis.a094.A094406;
import irvine.oeis.a193.A193585;
import irvine.oeis.a225.A225885;
import irvine.oeis.a245.A245371;
import irvine.oeis.a270.A270295;
import irvine.oeis.a270.A270304;
import irvine.oeis.a270.A270340;
import irvine.oeis.a270.A270341;

import junit.framework.TestCase;

public class DigitDynamicsTest extends TestCase {

  public void testHappyHeights() {
    final Sequence happy = new A001273();
    for (final long expected : new long[] {1, 10, 13, 23, 19, 7, 356, 78999}) {
      assertEquals(Z.valueOf(expected), happy.next());
    }
    // The original implementation also supplied this value beyond DATA.
    assertEquals(Z.TEN.pow(973).multiply(3789).subtract(1), happy.next());
    final Sequence unhappy = new A094406();
    for (final long expected : new long[] {4, 2, 11, 15, 5, 3, 14, 45, 36, 6, 112, 269, 15999}) {
      assertEquals(Z.valueOf(expected), unhappy.next());
    }
    assertEquals(Z.TEN.pow(196).multiply(578).subtract(1), unhappy.next());
  }

  public void testCycleCounts() {
    final Sequence cycles = new A193585();
    for (int b = 2; b <= 14; ++b) {
      final Set<Set<Integer>> allCycles = new HashSet<>();
      for (int n = 1; n < b * b; ++n) {
        int k = n;
        final List<Integer> path = new ArrayList<>();
        while (!path.contains(k)) {
          path.add(k);
          k = Functions.DIGIT_SUM_SQUARES.i(b, k);
        }
        allCycles.add(new HashSet<>(path.subList(path.indexOf(k), path.size())));
      }
      assertEquals(Z.valueOf(allCycles.stream().filter(s -> s.size() > 1).count()), cycles.next());
    }
  }

  private void checkFixedPoints(final Sequence seq, final int b) {
    for (long n = 0; n <= 20000; ++n) {
      if (Functions.DIGIT_SUM_SQUARES.l(b, n * n) == n) {
        assertEquals(Z.valueOf(n), seq.next());
      }
    }
    assertNull(seq.next());
  }

  public void testFiniteFixedPoints() {
    checkFixedPoints(new A270340(), 13);
    checkFixedPoints(new A270304(), 15);
    checkFixedPoints(new A270295(), 27);
    checkFixedPoints(new A270341(), 43);
  }

  private void checkTrimming(final Sequence seq, final int width) {
    for (long n = 1; n <= 500; ++n) {
      final String square = Long.toString(n * n);
      if (square.length() >= width) {
        final String suffix = square.substring(width);
        if (suffix.isEmpty() || new Z(suffix).isSquare()) {
          assertEquals(Z.valueOf(n * n), seq.next());
        }
      }
    }
    assertTrue(seq.next().compareTo(Z.valueOf(500 * 500)) > 0);
  }

  public void testTrimming() {
    checkTrimming(new A225885(), 1);
    checkTrimming(new A245371(), 2);
  }
}
