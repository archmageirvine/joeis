package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the square-subblock sum count with two boundary layers.
 * @author Gregory Morse
 */
public class EqualSquareSubblockTwoTest extends TestCase {

  public void testSideFour() {
    assertEquals(Z.valueOf(68), new EqualSquareSubblockSumSequence(4, 6, 2).next());
    assertEquals(Z.valueOf(168), new EqualSquareSubblockSumSequence(4, 14, 2).next());
  }
}
