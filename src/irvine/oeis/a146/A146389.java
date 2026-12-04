package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146389 Number of n X n binary arrays with all ones connected only in a 1000-1100-0111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146389 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146389() {
    super(1, "1000-1100-0111", Symmetry.NONE);
  }
}
