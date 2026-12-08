package irvine.oeis;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a381.A381019;
import junit.framework.TestCase;

/**
 * Direct comparison against the full-window definition of A381019.
 * @author Gregory Morse
 */
public class ScheduledGreedyTest extends TestCase {

  private static boolean eligible(final List<Integer> values, final int k) {
    for (int j = values.size() - 1; j >= Math.max(0, values.size() - k); --j) {
      if (Functions.GCD.i(k, values.get(j)) > 1) {
        return false;
      }
    }
    return true;
  }

  public void testLiteralWindow() {
    final List<Integer> values = new ArrayList<>();
    final Set<Integer> used = new HashSet<>();
    final A381019 scheduled = new A381019();
    final A381019.Inverse inverse = new A381019.Inverse();
    int smallestMissing = 1;
    for (int n = 1; n <= 400; ++n) {
      int k = smallestMissing;
      while (used.contains(k) || !eligible(values, k)) {
        ++k;
      }
      assertEquals(Z.valueOf(k), scheduled.next());
      assertEquals(Z.valueOf(n), inverse.a(k));
      used.add(k);
      values.add(k);
      while (used.contains(smallestMissing)) {
        ++smallestMissing;
      }
      assertEquals(Z.valueOf(smallestMissing), scheduled.leastUnused());
    }
  }
}
