package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the fixed-size square-subblock recurrence.
 * @author Gregory Morse
 */
public class FixedSquareSubblockSumTest extends TestCase {

  public void testSideThree() {
    final Sequence seq = new FixedSquareSubblockSumSequence(3, 3, 4);
    assertEquals(Z.valueOf(135), seq.next());
    assertEquals(new EqualSquareSubblockSumSequence(4, 4).next(), seq.next());
  }

  public void testUnequalResidueGroups() {
    final Sequence seq = new FixedSquareSubblockSumSequence(5, 5, 4);
    assertEquals(Z.valueOf(12675), seq.next());
    assertEquals(new EqualSquareSubblockSumSequence(6, 4).next(), seq.next());
  }

  public void testRejectAmbiguousSquarePairs() {
    try {
      new FixedSquareSubblockSumSequence(3, 3, 25);
      fail("Distinct square pair sums are required");
    } catch (final IllegalArgumentException e) {
      assertEquals("The square pair sums must be distinct", e.getMessage());
    }
  }
}
