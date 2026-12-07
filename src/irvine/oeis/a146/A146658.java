package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146658 Number of n X n binary arrays with all ones connected only in a 1100-0111-0001 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146658 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146658() {
    super(1, "1100-0111-0001", Symmetry.NONE);
  }
}
