package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146674 Number of n X n binary arrays with all ones connected only in a 1100-0111-1100 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146674 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146674() {
    super(1, "1100-0111-1100", Symmetry.NONE);
  }
}
