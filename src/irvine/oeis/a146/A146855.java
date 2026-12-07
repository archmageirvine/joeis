package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146855 Number of n X n binary arrays with all ones connected only in a 1101-0111-0100 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146855 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146855() {
    super(1, "1101-0111-0100", Symmetry.NONE);
  }
}
