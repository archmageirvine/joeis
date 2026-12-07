package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146851 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1100-1111-0001 pattern in any orientation.
 * in a 1100-1111-0001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146851 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146851() {
    super(1, "1100-1111-0001", Symmetry.DIAGONALS);
  }
}
