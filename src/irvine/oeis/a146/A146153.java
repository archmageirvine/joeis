package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146153 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only either as two by three or three by two blocks.
 * as two by three or three by two blocks.
 * @author Gregory Morse
 */
public class A146153 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146153() {
    super(1, "111-111", Symmetry.HORIZONTAL);
  }
}
