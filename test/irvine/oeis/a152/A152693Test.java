package irvine.oeis.a152;

import irvine.math.function.Functions;
import junit.framework.TestCase;

/**
 * Check the two-window and three-window boundary cases.
 * @author Gregory Morse
 */
public class A152693Test extends TestCase {

  public void testShortWindows() {
    final A152693 seq = new A152693();
    for (int n = 1; n <= 9; ++n) {
      // At n=9 the two windows differ by the two distinct endpoints.
      assertEquals(Functions.FACTORIAL.z(n), seq.next());
    }
    // At n=10 only the first and third windows can have equal sums.
    // Count ordered pairs of disjoint 2-subsets with equal sums.
    int collisions = 0;
    for (int a = 0; a < 10; ++a) {
      for (int b = a + 1; b < 10; ++b) {
        for (int c = a + 1; c < 10; ++c) {
          final int d = a + b - c;
          if (c < d && d < b) {
            ++collisions;
          }
        }
      }
    }
    assertEquals(Functions.FACTORIAL.z(10).subtract(Functions.FACTORIAL.z(6).multiply(8L * collisions)), seq.next());
  }
}
