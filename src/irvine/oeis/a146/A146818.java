package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146818 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1000-1110-0111 pattern in any orientation.
 * 1000-1110-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146818 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146818() {
    super(1, "1000-1110-0111", Symmetry.DIAGONAL, true);
  }
}
