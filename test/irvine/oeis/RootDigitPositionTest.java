package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.base.RootDigitPosition;
import junit.framework.TestCase;

/**
 * Test integer roots and digit strings spanning the decimal point or a block boundary.
 * @author Gregory Morse
 */
public class RootDigitPositionTest extends TestCase {

  public void testPosition() {
    assertEquals(Z.ONE, RootDigitPosition.position(0, 3, "0"));
    assertEquals(Z.TWO, RootDigitPosition.position(100, 2, "0"));
    assertEquals(Z.NEG_ONE, RootDigitPosition.position(27, 3, "0"));
    assertEquals(Z.ONE, RootDigitPosition.position(2, 3, "12599"));
    assertEquals(Z.valueOf(16), RootDigitPosition.position(2, 2, "50488"));
  }
}
