package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147352 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 01010-11111-00100 pattern in any orientation.
 * 01010-11111-00100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147352 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147352() {
    super(1, "01010-11111-00100", Symmetry.HALF_TURN);
  }
}
