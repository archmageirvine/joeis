package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146154 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only either as two by three or three by two blocks.
 * only either as two by three or three by two blocks.
 * @author Gregory Morse
 */
public class A146154 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146154() {
    super(1, "111-111", Symmetry.AXES);
  }
}
