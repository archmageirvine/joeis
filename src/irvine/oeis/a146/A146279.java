package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146279 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 110-111-111 pattern in any orientation.
 * 110-111-111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146279 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146279() {
    super(1, "110-111-111", Symmetry.HALF_TURN);
  }
}
