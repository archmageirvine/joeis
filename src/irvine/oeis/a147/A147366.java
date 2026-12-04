package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147366 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 01110-11111 pattern in any orientation.
 * 01110-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147366 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147366() {
    super(1, "01110-11111", Symmetry.QUARTER_TURN);
  }
}
