package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146405 Number of n X n binary arrays with all ones connected only in a 1000-1111-0100 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146405 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146405() {
    super(1, "1000-1111-0100", Symmetry.NONE);
  }
}
