package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146234 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 110-111-001 pattern in any orientation.
 * only in a 110-111-001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146234 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146234() {
    super(1, "110-111-001", Symmetry.AXES);
  }
}
