package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147023 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 01000-11111-01000 pattern in any orientation.
 * in a 01000-11111-01000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147023 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147023() {
    super(1, "01000-11111-01000", Symmetry.DIAGONALS);
  }
}
