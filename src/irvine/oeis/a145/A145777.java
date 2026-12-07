package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145777 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only either two adjacent vertically or two adjacent horizontally.
 * either two adjacent vertically or two adjacent horizontally.
 * @author Gregory Morse
 */
public class A145777 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145777() {
    super(1, "11", Symmetry.DIAGONALS);
  }
}
