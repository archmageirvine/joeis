package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145793 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only either four adjacent vertically or four adjacent horizontally.
 * either four adjacent vertically or four adjacent horizontally.
 * @author Gregory Morse
 */
public class A145793 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145793() {
    super(1, "1111", Symmetry.DIAGONALS);
  }
}
