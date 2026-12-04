package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146281 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 111-110-111 pattern in any orientation.
 * 111-110-111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146281 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146281() {
    super(1, "111-110-111", Symmetry.HORIZONTAL);
  }
}
