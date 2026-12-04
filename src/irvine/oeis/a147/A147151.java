package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147151 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1000-1100-0111-0010 pattern in any orientation.
 * in a 1000-1100-0111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147151 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147151() {
    super(1, "1000-1100-0111-0010", Symmetry.DIAGONALS);
  }
}
