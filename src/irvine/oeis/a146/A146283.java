package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146283 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 111-110-111 pattern in any orientation.
 * pattern in any orientation.
 * @author Gregory Morse
 */
public class A146283 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146283() {
    super(1, "111-110-111", Symmetry.DIAGONAL, true);
  }
}
