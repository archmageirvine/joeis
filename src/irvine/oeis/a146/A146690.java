package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146690 Number of n X n binary arrays with all ones connected only in a 1100-1100-0111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146690 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146690() {
    super(1, "1100-1100-0111", Symmetry.NONE);
  }
}
