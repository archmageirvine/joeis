package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146263 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 110-111-101 pattern in any orientation.
 * 110-111-101 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146263 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146263() {
    super(1, "110-111-101", Symmetry.HALF_TURN);
  }
}
