package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145861 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in two by two blocks.
 * in two by two blocks.
 * @author Gregory Morse
 */
public class A145861 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145861() {
    super(1, "11-11", Symmetry.DIAGONALS);
  }
}
