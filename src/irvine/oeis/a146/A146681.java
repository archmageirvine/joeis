package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146681 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 1100-0111-1100 pattern in any orientation.
 * 1100-0111-1100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146681 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146681() {
    super(1, "1100-0111-1100", Symmetry.HALF_TURN);
  }
}
