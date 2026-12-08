package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146275 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 110-111-111 pattern in any orientation.
 * pattern in any orientation.
 * @author Gregory Morse
 */
public class A146275 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146275() {
    super(1, "110-111-111", Symmetry.DIAGONAL, true);
  }
}
