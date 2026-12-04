package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146839 Number of n X n binary arrays with all ones connected only in a 1001-1111-1000 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146839 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146839() {
    super(1, "1001-1111-1000", Symmetry.NONE);
  }
}
