package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146626 Number of n X n binary arrays with all ones connected only in a 1010-1111-0010 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146626 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146626() {
    super(1, "1010-1111-0010", Symmetry.NONE);
  }
}
