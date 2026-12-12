package irvine.oeis.a343;

import irvine.math.Josephus;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the modular search against literal elimination.
 * @author Gregory Morse
 */
public class A343780Test extends TestCase {

  private boolean check(final int n, final long step) {
    for (int j = 1; j <= n; ++j) {
      if (Josephus.eliminated(2 * n, j, k -> step) <= n) {
        return false;
      }
    }
    return true;
  }

  public void testLeastStep() {
    final A343780 seq = new A343780();
    for (int n = 1; n <= 10; ++n) {
      long step = 1;
      while (!check(n, step)) {
        ++step;
      }
      assertEquals(Z.valueOf(step), seq.next());
    }
  }
}
