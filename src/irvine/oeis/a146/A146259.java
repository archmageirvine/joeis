package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146259 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 110-111-101 pattern in any orientation.
 * pattern in any orientation.
 * @author Gregory Morse
 */
public class A146259 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146259() {
    super(1, "110-111-101", Symmetry.DIAGONAL, true);
  }
}
