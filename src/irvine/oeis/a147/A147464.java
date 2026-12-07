package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147464 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 1100-1111-0011 pattern in any orientation.
 * in a 1100-1111-0011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147464 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147464() {
    super(1, "1100-1111-0011", Symmetry.DIAGONALS);
  }
}
