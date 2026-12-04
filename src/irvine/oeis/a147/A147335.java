package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147335 Number of n X n binary arrays symmetric about both diagonal and antidiagonal with all ones connected only in a 01000-11100-00111-00010 pattern in any orientation.
 * in a 01000-11100-00111-00010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147335 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147335() {
    super(1, "01000-11100-00111-00010", Symmetry.DIAGONALS);
  }
}
