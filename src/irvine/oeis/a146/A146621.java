package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146621 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1001-1111 pattern in any orientation.
 * pattern in any orientation.
 * @author Gregory Morse
 */
public class A146621 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146621() {
    super(1, "1001-1111", Symmetry.DIAGONAL, true);
  }
}
