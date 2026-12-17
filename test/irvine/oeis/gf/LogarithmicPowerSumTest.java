package irvine.oeis.gf;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Test logarithmic power sums against geometric series.
 * @author Gregory Morse
 */
public class LogarithmicPowerSumTest extends TestCase {

  public void testGeometric() {
    // -log(1-2x/(1-x)) = log(1-x) - log(1-3x).
    final Sequence seq = new LogarithmicPowerSum((k, j) -> Z.TWO);
    for (int k = 1; k < 40; ++k) {
      assertEquals(Z.THREE.pow(k).subtract(1), seq.next());
    }
  }
}
