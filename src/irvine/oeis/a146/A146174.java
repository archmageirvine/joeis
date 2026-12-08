package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146174 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 110-100-111 pattern in any orientation.
 * pattern in any orientation.
 * @author Gregory Morse
 */
public class A146174 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146174() {
    super(1, "110-100-111", Symmetry.DIAGONAL, true);
  }
}
