package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146815 Number of n X n binary arrays with all ones connected only in a 1000-1110-0111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146815 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146815() {
    super(1, "1000-1110-0111", Symmetry.NONE);
  }
}
