package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146393 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1000-1100-0111 pattern in any orientation.
 * in a 1000-1100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146393 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146393() {
    super(1, "1000-1100-0111", Symmetry.DIAGONALS);
  }
}
