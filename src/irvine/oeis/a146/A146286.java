package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146286 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 111-110-111 pattern in any orientation.
 * 111-110-111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146286 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146286() {
    super(1, "111-110-111", Symmetry.QUARTER_TURN);
  }
}
