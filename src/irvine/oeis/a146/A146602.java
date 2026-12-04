package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146602 Number of n X n binary arrays with all ones connected only in a 1000-1111-0001 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146602 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146602() {
    super(1, "1000-1111-0001", Symmetry.NONE);
  }
}
