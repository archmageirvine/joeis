package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146187 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 110-111-100 pattern in any orientation.
 * 110-111-100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146187 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146187() {
    super(1, "110-111-100", Symmetry.HALF_TURN);
  }
}
