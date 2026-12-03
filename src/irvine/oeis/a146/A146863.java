package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146863 Number of n X n binary arrays with all ones connected only in a 1101-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146863 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146863() {
    super(1, "1101-1111", Symmetry.NONE);
  }
}
