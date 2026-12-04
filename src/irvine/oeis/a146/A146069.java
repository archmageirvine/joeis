package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146069 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 5-point zee 1,1 2,1 2,2 2,3 3,3 in any orientation.
 * 5-point zee 1,1 2,1 2,2 2,3 3,3 in any orientation.
 * @author Gregory Morse
 */
public class A146069 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146069() {
    super(1, "100-111-001", Symmetry.QUARTER_TURN);
  }
}
