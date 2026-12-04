package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146184 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 110-111-100 pattern in any orientation.
 * in a 110-111-100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146184 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146184() {
    super(1, "110-111-100", Symmetry.DIAGONALS);
  }
}
