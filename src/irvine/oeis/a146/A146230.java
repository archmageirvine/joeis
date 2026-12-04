package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146230 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1100-1111 pattern in any orientation.
 * 1100-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146230 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146230() {
    super(1, "1100-1111", Symmetry.QUARTER_TURN);
  }
}
