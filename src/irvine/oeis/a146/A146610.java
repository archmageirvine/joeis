package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146610 Number of n X n binary arrays with all ones connected only in a 1000-1111-0110 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146610 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146610() {
    super(1, "1000-1111-0110", Symmetry.NONE);
  }
}
