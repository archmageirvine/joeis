package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146843 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all 1's connected only in a 1001-1111-1000 pattern in any orientation.
 * in a 1001-1111-1000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146843 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146843() {
    super(1, "1001-1111-1000", Symmetry.DIAGONALS);
  }
}
