package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146807 Number of n X n binary arrays with all ones connected only in a 1000-1010-1111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146807 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146807() {
    super(1, "1000-1010-1111", Symmetry.NONE);
  }
}
