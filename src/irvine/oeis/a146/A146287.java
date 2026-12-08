package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146287 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 111-110-111 pattern in any orientation.
 * 111-110-111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146287 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146287() {
    super(1, "111-110-111", Symmetry.HALF_TURN);
  }
}
