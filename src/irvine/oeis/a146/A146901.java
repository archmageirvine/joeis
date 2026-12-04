package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146901 Number of n X n binary arrays with all ones connected only in a 0010-1110-0111-0100 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146901 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146901() {
    super(1, "0010-1110-0111-0100", Symmetry.NONE);
  }
}
