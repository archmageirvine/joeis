package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146258 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 110-111-101 pattern in any orientation.
 * only in a 110-111-101 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146258 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146258() {
    super(1, "110-111-101", Symmetry.AXES);
  }
}
