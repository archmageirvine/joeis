package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146783 Number of n X n binary arrays with all ones connected only in a 0100-1100-1111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146783 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146783() {
    super(1, "0100-1100-1111", Symmetry.NONE);
  }
}
