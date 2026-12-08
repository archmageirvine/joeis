package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146998 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 00100-00100-11111 pattern in any orientation.
 * 00100-00100-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146998 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146998() {
    super(1, "00100-00100-11111", Symmetry.DIAGONAL, true);
  }
}
