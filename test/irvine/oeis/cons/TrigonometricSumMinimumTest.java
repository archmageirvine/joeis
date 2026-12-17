package irvine.oeis.cons;

import irvine.math.cr.CR;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class TrigonometricSumMinimumTest extends TestCase {

  public void testZeroLocalMinimum() {
    // At pi/2 the four-term sine-minus-cosine sum has a local minimum of zero.
    // The global minimum is lower even than the value -4 at zero.
    final CR value = new TrigonometricSumMinimum(1, 4, 1, -1, false).getCR();
    assertTrue(value.compareTo(CR.valueOf(4)) > 0);
  }

  public void testCosines() {
    // cos(x) + cos(2x) = 2(cos(x) + 1/4)^2 - 9/8.
    final CR value = new TrigonometricSumMinimum(1, 2, 0, 1, false).getCR();
    final CR x = new TrigonometricSumMinimum(1, 2, 0, 1, true).getCR();
    assertEquals(0, value.compareTo(CR.NINE.divide(8), -100));
    assertEquals(0, x.cos().compareTo(CR.NEG_ONE.divide(4), -100));
    assertTrue(x.compareTo(CR.PI) < 0);
  }
}
