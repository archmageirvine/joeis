package irvine.oeis.cons;

import irvine.math.cr.CR;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class DyadicHarmonicSumTest extends TestCase {

  public void testGeometric() {
    final CR result = new DyadicHarmonicSum(1, 0, 0, 1).getCR();
    assertTrue(result.subtract(CR.TWO.log().multiply(2)).getApprox(-160).isZero());
  }

  public void testShift() {
    final CR result = new DyadicHarmonicSum(0, 1, 1, 1).getCR();
    assertTrue(result.subtract(CR.TWO.log().square()).getApprox(-160).isZero());
  }
}
