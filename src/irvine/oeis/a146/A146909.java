package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146909 Number of n X n binary arrays with all ones connected only in a 0100-1110-0111-0010 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146909 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146909() {
    super(1, "0100-1110-0111-0010", Symmetry.NONE);
  }
}
