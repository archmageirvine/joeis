package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146453 Number of n X n binary arrays with all ones connected only in a 1100-0111-0010 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146453 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146453() {
    super(1, "1100-0111-0010", Symmetry.NONE);
  }
}
