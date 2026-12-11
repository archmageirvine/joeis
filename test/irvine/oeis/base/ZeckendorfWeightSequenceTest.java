package irvine.oeis.base;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a007.A007895;
import junit.framework.TestCase;

/**
 * Tests direct Zeckendorf weights against the stock sequential implementation.
 * @author Gregory Morse
 */
public class ZeckendorfWeightSequenceTest extends TestCase {

  public void testInitialWeights() {
    final Sequence reference = new A007895();
    for (int n = 0; n < 200; ++n) {
      assertEquals(reference.next(), ZeckendorfWeightSequence.weight(Z.valueOf(n)));
    }
  }

  public void testLargeWeight() {
    final Z f = Functions.FIBONACCI.z(1000);
    final Z g = Functions.FIBONACCI.z(998);
    assertEquals(Z.ONE, ZeckendorfWeightSequence.weight(f));
    assertEquals(Z.TWO, ZeckendorfWeightSequence.weight(f.add(g)));
  }
}
