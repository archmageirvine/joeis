package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146924 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 0110-1111-0110 pattern in any orientation.
 * 0110-1111-0110 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146924 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146924() {
    super(1, "0110-1111-0110", Symmetry.HALF_TURN, true);
  }
}
