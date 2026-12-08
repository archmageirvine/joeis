package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146436 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 101-111-101 pattern in any orientation.
 * 101-111-101 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146436 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146436() {
    super(1, "101-111-101", Symmetry.HALF_TURN);
  }
}
