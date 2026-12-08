package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146057 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 2X3 U in any orientation.
 * any orientation.
 * @author Gregory Morse
 */
public class A146057 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146057() {
    super(1, "101-111", Symmetry.DIAGONAL, true);
  }
}
