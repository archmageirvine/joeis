package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146775 Number of n X n binary arrays with all ones connected only in a 0010-1010-1111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146775 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146775() {
    super(1, "0010-1010-1111", Symmetry.NONE);
  }
}
