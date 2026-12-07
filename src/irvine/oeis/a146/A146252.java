package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146252 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 110-111-011 pattern in any orientation.
 * in a 110-111-011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146252 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146252() {
    super(1, "110-111-011", Symmetry.DIAGONALS);
  }
}
