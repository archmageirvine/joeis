package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146062 Number of n X n binary arrays symmetric under 180 degree rotation with all 1's connected only in a 2 X 3 U in any orientation.
 * U in any orientation.
 * @author Gregory Morse
 */
public class A146062 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146062() {
    super(1, "101-111", Symmetry.HALF_TURN);
  }
}
