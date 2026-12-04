package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146861 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1101-0111-0100 pattern in any orientation.
 * 1101-0111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146861 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146861() {
    super(1, "1101-0111-0100", Symmetry.QUARTER_TURN);
  }
}
