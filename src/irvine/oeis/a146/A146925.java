package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146925 Number of n X n binary arrays with all ones connected only in a 1001-1111-1001 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146925 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146925() {
    super(1, "1001-1111-1001", Symmetry.NONE);
  }
}
