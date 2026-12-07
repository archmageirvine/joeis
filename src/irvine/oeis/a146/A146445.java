package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146445 Number of n X n binary arrays with all ones connected only in a 1100-0110-0011 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146445 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146445() {
    super(1, "1100-0110-0011", Symmetry.NONE);
  }
}
