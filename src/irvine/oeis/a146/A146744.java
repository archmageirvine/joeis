package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146744 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 1110-1111 pattern in any orientation.
 * 1110-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146744 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146744() {
    super(1, "1110-1111", Symmetry.HALF_TURN);
  }
}
