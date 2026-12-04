package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147071 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 10000-11111-00001 pattern in any orientation.
 * in a 10000-11111-00001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147071 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147071() {
    super(1, "10000-11111-00001", Symmetry.DIAGONALS);
  }
}
