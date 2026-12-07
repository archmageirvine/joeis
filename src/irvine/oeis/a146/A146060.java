package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146060 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 2X3 U in any orientation.
 * in any orientation.
 * @author Gregory Morse
 */
public class A146060 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146060() {
    super(1, "101-111", Symmetry.QUARTER_TURN);
  }
}
