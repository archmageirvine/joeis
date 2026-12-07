package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146254 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 110-111-011 pattern in any orientation.
 * 110-111-011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146254 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146254() {
    super(1, "110-111-011", Symmetry.QUARTER_TURN);
  }
}
