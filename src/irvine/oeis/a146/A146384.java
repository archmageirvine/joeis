package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146384 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 0110-1111 pattern in any orientation.
 * pattern in any orientation.
 * @author Gregory Morse
 */
public class A146384 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146384() {
    super(1, "0110-1111", Symmetry.DIAGONAL, true);
  }
}
