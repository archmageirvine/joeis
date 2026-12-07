package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146461 Number of n X n binary arrays with all ones connected only in a 1100-0111-0100 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146461 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146461() {
    super(1, "1100-0111-0100", Symmetry.NONE);
  }
}
