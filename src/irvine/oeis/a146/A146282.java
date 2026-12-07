package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146282 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 111-110-111 pattern in any orientation.
 * only in a 111-110-111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146282 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146282() {
    super(1, "111-110-111", Symmetry.AXES);
  }
}
