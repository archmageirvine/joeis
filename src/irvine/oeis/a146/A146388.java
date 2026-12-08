package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146388 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 0110-1111 pattern in any orientation.
 * 0110-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146388 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146388() {
    super(1, "0110-1111", Symmetry.HALF_TURN);
  }
}
