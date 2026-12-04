package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146871 Number of n X n binary arrays with all ones connected only in a 1110-0100-0111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146871 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146871() {
    super(1, "1110-0100-0111", Symmetry.NONE);
  }
}
