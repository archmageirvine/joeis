package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146741 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1110-1111 pattern in any orientation.
 * pattern in any orientation.
 * @author Gregory Morse
 */
public class A146741 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146741() {
    super(1, "1110-1111", Symmetry.DIAGONAL, true);
  }
}
