package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146417 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1000-1111-1000 pattern in any orientation.
 * in a 1000-1111-1000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146417 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146417() {
    super(1, "1000-1111-1000", Symmetry.DIAGONALS);
  }
}
