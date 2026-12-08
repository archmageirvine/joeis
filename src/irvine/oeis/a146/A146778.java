package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146778 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 0010-1010-1111 pattern in any orientation.
 * 0010-1010-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146778 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146778() {
    super(1, "0010-1010-1111", Symmetry.DIAGONAL, true);
  }
}
