package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145761 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only either three adjacent vertically or three adjacent horizontally.
 * either three adjacent vertically or three adjacent horizontally.
 * @author Gregory Morse
 */
public class A145761 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145761() {
    super(1, "111", Symmetry.DIAGONALS);
  }
}
