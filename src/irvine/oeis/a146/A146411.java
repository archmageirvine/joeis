package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146411 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1000-1111-0100 pattern in any orientation.
 * 1000-1111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146411 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146411() {
    super(1, "1000-1111-0100", Symmetry.QUARTER_TURN);
  }
}
