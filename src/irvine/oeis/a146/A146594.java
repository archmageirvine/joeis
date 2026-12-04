package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146594 Number of n X n binary arrays with all ones connected only in a 1000-1000-1111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146594 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146594() {
    super(1, "1000-1000-1111", Symmetry.NONE);
  }
}
