package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146240 Number of n X n binary arrays with all ones connected only in a 110-111-010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146240 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146240() {
    super(1, "110-111-010", Symmetry.NONE);
  }
}
