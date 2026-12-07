package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146144 Number of n X n binary arrays with all ones connected only in an em 1,1 1,2 2,2 2,3 3,3 in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146144 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146144() {
    super(1, "110-011-001", Symmetry.NONE);
  }
}
