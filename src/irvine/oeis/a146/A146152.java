package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146152 Number of n X n binary arrays with all ones connected only either as two by three or three by two blocks.
 * @author Gregory Morse
 */
public class A146152 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146152() {
    super(1, "111-111", Symmetry.NONE);
  }
}
