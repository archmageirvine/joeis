package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147189 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 11000-01110-00011 pattern in any orientation.
 * in a 11000-01110-00011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147189 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147189() {
    super(1, "11000-01110-00011", Symmetry.DIAGONALS);
  }
}
