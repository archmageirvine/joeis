package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147443 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 1010-1111-1010 pattern in any orientation.
 * 1010-1111-1010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147443 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147443() {
    super(1, "1010-1111-1010", Symmetry.HALF_TURN);
  }
}
