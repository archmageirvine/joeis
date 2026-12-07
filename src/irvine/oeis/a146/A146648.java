package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146648 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1010-1111-1000 pattern in any orientation.
 * 1010-1111-1000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146648 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146648() {
    super(1, "1010-1111-1000", Symmetry.QUARTER_TURN);
  }
}
