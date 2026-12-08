package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146424 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1010-1111 pattern in any orientation.
 * pattern in any orientation.
 * @author Gregory Morse
 */
public class A146424 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146424() {
    super(1, "1010-1111", Symmetry.DIAGONAL, true);
  }
}
