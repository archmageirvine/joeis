package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146236 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 110-111-001 pattern in any orientation.
 * in a 110-111-001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146236 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146236() {
    super(1, "110-111-001", Symmetry.DIAGONALS);
  }
}
