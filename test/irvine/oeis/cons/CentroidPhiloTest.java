package irvine.oeis.cons;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo.Measure;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class CentroidPhiloTest extends TestCase {

  public void testRightAngle() {
    final CR result = new CentroidPhilo(0, CR.ONE, CR.ONE, Measure.B).getCR();
    assertTrue(result.multiply(3).subtract(CR.TWO.sqrt().multiply(2)).getApprox(-64).isZero());
  }

  public void testAcute() {
    // When a^2/b^2 = 5, the optimizing parameter is exactly 2.
    final CR result = new CentroidPhilo(1, CR.FIVE, CR.ONE, Measure.A).getCR();
    assertTrue(result.square().multiply(2).subtract(3).getApprox(-64).isZero());
  }
}
