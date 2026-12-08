package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146380 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 0100-1111-0100 pattern in any orientation.
 * 0100-1111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146380 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146380() {
    super(1, "0100-1111-0100", Symmetry.HALF_TURN, true);
  }
}
