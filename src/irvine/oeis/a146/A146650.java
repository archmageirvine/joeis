package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146650 Number of n X n binary arrays with all ones connected only in a 1100-0100-1111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146650 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146650() {
    super(1, "1100-0100-1111", Symmetry.NONE);
  }
}
