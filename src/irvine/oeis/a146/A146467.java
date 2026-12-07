package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146467 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1100-0111-0100 pattern in any orientation.
 * 1100-0111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146467 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146467() {
    super(1, "1100-0111-0100", Symmetry.QUARTER_TURN);
  }
}
