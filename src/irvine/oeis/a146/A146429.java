package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146429 Number of n X n binary arrays with all ones connected only in a 101-111-101 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146429 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146429() {
    super(1, "101-111-101", Symmetry.NONE);
  }
}
