package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146156 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only either as two by three or three by two blocks.
 * either as two by three or three by two blocks.
 * @author Gregory Morse
 */
public class A146156 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146156() {
    super(1, "111-111", Symmetry.DIAGONALS);
  }
}
