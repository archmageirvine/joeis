package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146054 Number of n X n binary arrays with all ones connected only in a 2X3 U in any orientation.
 * @author Gregory Morse
 */
public class A146054 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146054() {
    super(1, "101-111", Symmetry.NONE);
  }
}
