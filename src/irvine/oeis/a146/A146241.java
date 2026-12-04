package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146241 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 110-111-010 pattern in any orientation.
 * 110-111-010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146241 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146241() {
    super(1, "110-111-010", Symmetry.HORIZONTAL);
  }
}
