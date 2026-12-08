package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145792 Number of n X n binary arrays symmetric about main diagonal with all ones connected only either four adjacent vertically or four adjacent horizontally.
 * adjacent vertically or four adjacent horizontally.
 * @author Gregory Morse
 */
public class A145792 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145792() {
    super(1, "1111", Symmetry.DIAGONAL, true);
  }
}
