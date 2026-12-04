package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147510 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 11110-01111 pattern in any orientation.
 * connected only in a 11110-01111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147510 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147510() {
    super(1, "11110-01111", Symmetry.DIHEDRAL);
  }
}
