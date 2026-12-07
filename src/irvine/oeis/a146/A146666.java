package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146666 Number of n X n binary arrays with all ones connected only in a 1100-0111-0110 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146666 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146666() {
    super(1, "1100-0111-0110", Symmetry.NONE);
  }
}
