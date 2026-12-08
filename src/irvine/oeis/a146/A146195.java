package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146195 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 101-111-100 pattern in any orientation.
 * 101-111-100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146195 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146195() {
    super(1, "101-111-100", Symmetry.HALF_TURN, true);
  }
}
