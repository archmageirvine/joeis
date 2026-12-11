package irvine.math.partition;

import irvine.math.partition.PrimeIndexOrder.Alternating;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test the order and multiplicity conventions on small partitions.
 * @author Gregory Morse
 */
public class PrimeIndexOrderTest extends TestCase {

  public void testAlternationAndHalves() {
    final PrimeIndexOrder order = new PrimeIndexOrder(Z.valueOf(72)); // 1,1,1,2,2
    assertEquals(Z.SEVEN, order.weight());
    assertEquals(Z.ONE, order.alternating(Alternating.STANDARD));
    assertEquals(Z.ONE, order.alternating(Alternating.REVERSED));
    assertEquals(Z.ONE, order.alternating(Alternating.HALF));
    assertEquals(Z.THREE, order.alternating(Alternating.SKEW));
    assertEquals(Z.FOUR, order.alternating(Alternating.WEIGHTED));
    assertEquals(Z.TWO, order.alternating(Alternating.REVERSE_WEIGHTED));
    assertEquals(Z.TWO, order.half(false, false));
    assertEquals(Z.THREE, order.half(false, true));
    assertEquals(Z.FOUR, order.half(true, false));
    assertEquals(Z.FIVE, order.half(true, true));
  }

  public void testRuns() {
    final PrimeIndexOrder order = new PrimeIndexOrder(Z.valueOf(72));
    assertEquals(Z.THREE, order.runExtremum(false));
    assertEquals(Z.FOUR, order.runExtremum(true));
    assertFalse(order.distinctPrimePowerWeights());
    assertFalse(order.repeatedSemiprimeWeight());
    assertTrue(new PrimeIndexOrder(Z.valueOf(90)).repeatedSemiprimeWeight());
    final PrimeIndexOrder distinct = new PrimeIndexOrder(Z.valueOf(30));
    assertEquals(Z.THREE, distinct.multiplicityExtremum(false));
    assertEquals(Z.NINE, distinct.multiplicityExtremum(true));
    assertEquals(Z.ONE, distinct.increasingRunMinima());
    assertEquals(Z.FIVE, distinct.greatestTwo());
  }
}
