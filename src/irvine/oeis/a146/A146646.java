package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146646 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1010-1111-1000 pattern in any orientation.
 * in a 1010-1111-1000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146646 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146646() {
    super(1, "1010-1111-1000", Symmetry.DIAGONALS);
  }
}
