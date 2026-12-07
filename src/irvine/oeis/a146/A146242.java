package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146242 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 110-111-010 pattern in any orientation.
 * only in a 110-111-010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146242 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146242() {
    super(1, "110-111-010", Symmetry.AXES);
  }
}
