package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146248 Number of n X n binary arrays with all ones connected only in a 110-111-011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146248 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146248() {
    super(1, "110-111-011", Symmetry.NONE);
  }
}
