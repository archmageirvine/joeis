package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class RestrictedThreeSquaresTest extends TestCase {

  public void testEqualPairs() {
    final Sequence seq = new RestrictedThreeSquares(0, x -> x * x, (a, b, c, d) -> a == b && c == d);
    for (int n = 0; n <= 100; ++n) {
      int count = 0;
      for (int a = 0; a <= 7; ++a) {
        for (int c = 0; c <= 7; ++c) {
          if (2 * (a * a + c * c) == n) {
            ++count;
          }
        }
      }
      assertEquals(Z.valueOf(count), seq.next());
    }
  }
}
