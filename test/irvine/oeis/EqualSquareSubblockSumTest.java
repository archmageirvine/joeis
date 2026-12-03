package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the square-subblock sum count using independently enumerated small arrays.
 * @author Gregory Morse
 */
public class EqualSquareSubblockSumTest extends TestCase {

  public void testSideTwo() {
    assertEquals(Z.ONE, new EqualSquareSubblockSumSequence(2, 4).next());
    assertEquals(Z.ZERO, new EqualSquareSubblockSumSequence(2, 6).next());
  }

  public void testSumSix() {
    final Sequence seq = new EqualSquareSubblockSumSequence(3, 6);
    for (final long expected : new long[] {32, 2060, 141880, 4854272}) {
      assertEquals(Z.valueOf(expected), seq.next());
    }
  }
}
