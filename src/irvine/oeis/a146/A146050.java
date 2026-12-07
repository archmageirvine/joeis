package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146050 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 2X2 block with tail 1,1 1,2 1,3 2,2 2,3 in any orientation.
 * in a 2X2 block with tail 1,1 1,2 1,3 2,2 2,3 in any orientation.
 * @author Gregory Morse
 */
public class A146050 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146050() {
    super(1, "111-011", Symmetry.DIAGONALS);
  }
}
