package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146177 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 110-100-111 pattern in any orientation.
 * 110-100-111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146177 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146177() {
    super(1, "110-100-111", Symmetry.QUARTER_TURN);
  }
}
