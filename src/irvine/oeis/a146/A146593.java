package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146593 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 0110-1111-0100 pattern in any orientation.
 * 0110-1111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146593 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146593() {
    super(1, "0110-1111-0100", Symmetry.HALF_TURN);
  }
}
