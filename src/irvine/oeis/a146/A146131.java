package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146131 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 3X2 zee 1,1 1,2 1,3 2,3 2,4 in any orientation.
 * in a 3X2 zee 1,1 1,2 1,3 2,3 2,4 in any orientation.
 * @author Gregory Morse
 */
public class A146131 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146131() {
    super(1, "1110-0011", Symmetry.DIAGONALS);
  }
}
