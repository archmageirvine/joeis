package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a105.A105615;
import irvine.oeis.a105.A105616;
import irvine.oeis.a105.A105618;
import irvine.oeis.a134.A134090;
import irvine.oeis.a152.A152541;
import junit.framework.TestCase;

/**
 * Tests for right-to-left dependencies and row offsets in matrix triangles.
 * @author Gregory Morse
 */
public class TriangleRootTransformsTest extends TestCase {

  private static void check(final Sequence seq, final long... values) {
    for (final long value : values) {
      assertEquals(Z.valueOf(value), seq.next());
    }
  }

  public void testFractionalPowerRecurrence() {
    check(new A105615(), 1, 2, 1, 10, 4, 1, 74, 26, 6, 1);
  }

  public void testPascalPower() {
    check(new A134090(), 1, 1, 1, 3, 2, 1, 13, 9, 3, 1);
  }

  public void testWithinRowRecurrence() {
    check(new A152541(), 1, 2, 2, 16, 6, 3, 230, 54, 12, 4);
  }

  public void testProjections() {
    check(new A105616(), 1, 4, 26, 226);
    check(new A105618(), 1, 3, 15, 107);
  }
}
