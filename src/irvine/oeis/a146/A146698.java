package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146698 Number of n X n binary arrays with all ones connected only in a 1100-1111-0010 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146698 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146698() {
    super(1, "1100-1111-0010", Symmetry.NONE);
  }
}
