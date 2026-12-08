package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146629 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1010-1111-0010 pattern in any orientation.
 * 1010-1111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146629 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146629() {
    super(1, "1010-1111-0010", Symmetry.DIAGONAL, true);
  }
}
