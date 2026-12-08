package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check the fourth excess tile in the projected-image census.
 * @author Gregory Morse
 */
public class HyperbolicCoreBoundaryTest extends TestCase {

  public void testOrderSevenSquareTiling() {
    final Sequence free = new HyperbolicPolyominoSequence(16, 4, 7, false);
    final Sequence oriented = new HyperbolicPolyominoSequence(16, 4, 7, true);
    assertEquals(Z.valueOf(934128633), free.next());
    assertEquals(Z.valueOf(1868216994), oriented.next());
  }
}
