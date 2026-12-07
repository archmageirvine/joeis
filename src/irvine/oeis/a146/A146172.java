package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146172 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 110-100-111 pattern in any orientation.
 * 110-100-111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146172 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146172() {
    super(1, "110-100-111", Symmetry.HORIZONTAL);
  }
}
