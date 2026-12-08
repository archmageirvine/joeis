package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146733 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1110-0111-0100 pattern in any orientation.
 * 1110-0111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146733 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146733() {
    super(1, "1110-0111-0100", Symmetry.DIAGONAL, true);
  }
}
