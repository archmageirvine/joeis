package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146737 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 1110-0111-0100 pattern in any orientation.
 * 1110-0111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146737 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146737() {
    super(1, "1110-0111-0100", Symmetry.HALF_TURN);
  }
}
