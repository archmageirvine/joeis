package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146730 Number of n X n binary arrays with all ones connected only in a 1110-0111-0100 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146730 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146730() {
    super(1, "1110-0111-0100", Symmetry.NONE);
  }
}
