package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146866 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1101-1111 pattern in any orientation.
 * pattern in any orientation.
 * @author Gregory Morse
 */
public class A146866 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146866() {
    super(1, "1101-1111", Symmetry.DIAGONAL, true);
  }
}
