package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146280 Number of n X n binary arrays with all ones connected only in a 111-110-111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146280 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146280() {
    super(1, "111-110-111", Symmetry.NONE);
  }
}
