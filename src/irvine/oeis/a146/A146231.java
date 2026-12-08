package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146231 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 1100-1111 pattern in any orientation.
 * 1100-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146231 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146231() {
    super(1, "1100-1111", Symmetry.HALF_TURN);
  }
}
