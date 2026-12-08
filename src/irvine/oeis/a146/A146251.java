package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146251 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 110-111-011 pattern in any orientation.
 * pattern in any orientation.
 * @author Gregory Morse
 */
public class A146251 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146251() {
    super(1, "110-111-011", Symmetry.DIAGONAL, true);
  }
}
