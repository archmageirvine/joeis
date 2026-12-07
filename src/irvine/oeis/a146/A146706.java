package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146706 Number of n X n binary arrays with all ones connected only in a 1100-1111-0100 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146706 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146706() {
    super(1, "1100-1111-0100", Symmetry.NONE);
  }
}
