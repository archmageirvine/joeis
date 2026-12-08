package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146916 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 0100-1110-0111-0010 pattern in any orientation.
 * 0100-1110-0111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146916 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146916() {
    super(1, "0100-1110-0111-0010", Symmetry.HALF_TURN);
  }
}
