package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146923 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 0110-1111-0110 pattern in any orientation.
 * 0110-1111-0110 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146923 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146923() {
    super(1, "0110-1111-0110", Symmetry.QUARTER_TURN);
  }
}
