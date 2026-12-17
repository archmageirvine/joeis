package irvine.oeis.gf;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class DiagonalPowerSequenceTest extends TestCase {

  public void testGeometric() {
    final Sequence ordinary = new DiagonalPowerSequence(false, 1, n -> Z.TWO, n -> n.add(1), n -> Z.ZERO);
    final Sequence exponential = new DiagonalPowerSequence(true, 1, n -> n, n -> Z.ZERO, n -> Z.ONE);
    for (int k = 0; k < 15; ++k) {
      assertEquals(Z.ONE, ordinary.next());
      assertEquals(Z.ONE, exponential.next());
    }
  }
}
