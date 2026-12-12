package irvine.math.z;

import junit.framework.TestCase;

/**
 * Tests the exact quotient.
 * @author Gregory Morse
 */
public class ExactQuotientTest extends TestCase {

  public void testDivide() {
    assertEquals(Z.SIX, ExactQuotient.divide(Z.valueOf(42), 7));
    assertEquals(Z.SIX.negate(), ExactQuotient.divide(Z.valueOf(42), Z.SEVEN.negate()));
    assertEquals(Z.ZERO, ExactQuotient.divide(Z.ZERO, Z.SEVEN));
  }

  public void testRejectRemainder() {
    try {
      ExactQuotient.divide(Z.valueOf(-7), 3);
      fail();
    } catch (final ArithmeticException e) {
      assertEquals("Nonintegral quotient", e.getMessage());
    }
  }

  public void testRejectZeroDivisor() {
    try {
      ExactQuotient.divide(Z.ONE, Z.ZERO);
      fail();
    } catch (final ArithmeticException e) {
      // Expected.
    }
  }
}
