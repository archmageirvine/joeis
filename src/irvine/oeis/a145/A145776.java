package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145776 Number of n X n binary arrays symmetric about main diagonal with all ones connected only either two adjacent vertically or two adjacent horizontally.
 * adjacent vertically or two adjacent horizontally.
 * @author Gregory Morse
 */
public class A145776 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145776() {
    super(1, "11", Symmetry.DIAGONAL);
  }
}
