package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146570 Number of n X n binary arrays with all ones connected only in a 0100-0100-1111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146570 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146570() {
    super(1, "0100-0100-1111", Symmetry.NONE);
  }
}
