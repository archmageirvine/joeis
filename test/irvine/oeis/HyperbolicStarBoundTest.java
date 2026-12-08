package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check finite polyominoes past the first circuit containing three faces.
 * @author Gregory Morse
 */
public class HyperbolicStarBoundTest extends TestCase {

  public void testOrderFourOctagonalTiling() {
    final Sequence free = new HyperbolicPolyominoSequence(8, 8, 4, false);
    final Sequence oriented = new HyperbolicPolyominoSequence(8, 8, 4, true);
    assertEquals(Z.valueOf(238599), free.next());
    assertEquals(Z.valueOf(476437), oriented.next());
  }
}
