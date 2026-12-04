package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146270 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 110-111-110 pattern in any orientation.
 * 110-111-110 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146270 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146270() {
    super(1, "110-111-110", Symmetry.QUARTER_TURN);
  }
}
