package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146180 Number of n X n binary arrays with all ones connected only in a 110-111-100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146180 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146180() {
    super(1, "110-111-100", Symmetry.NONE);
  }
}
