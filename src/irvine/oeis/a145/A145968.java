package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145968 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a one by five or five by one block.
 * in a one by five or five by one block.
 * @author Gregory Morse
 */
public class A145968 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145968() {
    super(1, "11111", Symmetry.DIAGONALS);
  }
}
