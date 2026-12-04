package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146451 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1100-0110-0011 pattern in any orientation.
 * 1100-0110-0011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146451 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146451() {
    super(1, "1100-0110-0011", Symmetry.QUARTER_TURN);
  }
}
