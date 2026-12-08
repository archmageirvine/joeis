package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146243 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 110-111-010 pattern in any orientation.
 * pattern in any orientation.
 * @author Gregory Morse
 */
public class A146243 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146243() {
    super(1, "110-111-010", Symmetry.DIAGONAL, true);
  }
}
