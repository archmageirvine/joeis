package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a060.A060240;
import junit.framework.TestCase;

/**
 * Tests the group orders and the symmetric group triangle.
 * @author Gregory Morse
 */
public class CharacterDegreesTest extends TestCase {

  public void testDegrees() {
    final Sequence triangle = new A060240();
    assertEquals(Z.ONE, triangle.next());
    for (int n = 1; n <= 14; ++n) {
      for (final boolean alternating : new boolean[] {false, true}) {
        final Sequence seq = new CharacterDegrees(n, alternating);
        Z sum = Z.ZERO;
        Z d;
        while ((d = seq.next()) != null) {
          if (!alternating) {
            assertEquals(triangle.next(), d);
          }
          sum = sum.add(d.square());
        }
        assertEquals(Functions.FACTORIAL.z(n), alternating && n >= 2 ? sum.multiply2() : sum);
      }
    }
  }
}
