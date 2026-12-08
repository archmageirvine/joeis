package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146637 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1010-1111-0100 pattern in any orientation.
 * 1010-1111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146637 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146637() {
    super(1, "1010-1111-0100", Symmetry.DIAGONAL, true);
  }
}
