package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146858 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1101-0111-0100 pattern in any orientation.
 * 1101-0111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146858 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146858() {
    super(1, "1101-0111-0100", Symmetry.DIAGONAL, true);
  }
}
