package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147410 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1001-1001-1111 pattern in any orientation.
 * connected only in a 1001-1001-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147410 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147410() {
    super(1, "1001-1001-1111", Symmetry.DIHEDRAL);
  }
}
