package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a080.A080549;
import irvine.oeis.a080.A080550;
import irvine.oeis.a080.A080551;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class LuminationsTest extends TestCase {

  private void check(final Sequence seq, final int expected) {
    int total = 0;
    Z v;
    while ((v = seq.next()) != null) {
      total += v.intValueExact();
    }
    assertEquals(expected, total);
  }

  public void testOrbits() {
    check(new A080549(), 625);
    check(new A080550(), (625 + 2 * 25) / 3);
    check(new A080551(), (625 + 2 * 25 + 3 * 125) / 6);
  }
}
