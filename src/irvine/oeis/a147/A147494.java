package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147494 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 11101-10111 pattern in any orientation.
 * connected only in a 11101-10111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147494 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147494() {
    super(1, "11101-10111", Symmetry.DIHEDRAL);
  }
}
