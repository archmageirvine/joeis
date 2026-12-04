package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146831 Number of n X n binary arrays with all ones connected only in a 1001-1111-0100 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146831 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146831() {
    super(1, "1001-1111-0100", Symmetry.NONE);
  }
}
