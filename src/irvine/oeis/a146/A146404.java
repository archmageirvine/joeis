package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146404 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 1000-1111-0010 pattern in any orientation.
 * 1000-1111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146404 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146404() {
    super(1, "1000-1111-0010", Symmetry.HALF_TURN);
  }
}
