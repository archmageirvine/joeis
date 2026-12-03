package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146933 Number of n X n binary arrays with all ones connected only in a 1111-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146933 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146933() {
    super(1, "1111-1111", Symmetry.NONE);
  }
}
