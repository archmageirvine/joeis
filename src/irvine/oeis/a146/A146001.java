package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146001 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 3 X 3 plus 2,1 2,2 2,3 1,2 3,2.
 * in a 3 X 3 plus 2,1 2,2 2,3 1,2 3,2.
 * @author Gregory Morse
 */
public class A146001 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146001() {
    super(1, "010-111-010", Symmetry.DIAGONALS);
  }
}
