package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146448 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1100-0110-0011 pattern in any orientation.
 * 1100-0110-0011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146448 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146448() {
    super(1, "1100-0110-0011", Symmetry.DIAGONAL, true);
  }
}
