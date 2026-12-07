package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146000 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 3X3 plus 2,1 2,2 2,3 1,2 3,2.
 * 2,1 2,2 2,3 1,2 3,2.
 * @author Gregory Morse
 */
public class A146000 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146000() {
    super(1, "010-111-010", Symmetry.DIAGONAL);
  }
}
