package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146373 Number of n X n binary arrays with all ones connected only in a 0100-1111-0100 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146373 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146373() {
    super(1, "0100-1111-0100", Symmetry.NONE);
  }
}
