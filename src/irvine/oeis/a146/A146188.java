package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146188 Number of n X n binary arrays with all ones connected only in a 101-111-100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146188 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146188() {
    super(1, "101-111-100", Symmetry.NONE);
  }
}
