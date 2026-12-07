package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147457 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 11000-01111-11000 pattern in any orientation.
 * connected only in a 11000-01111-11000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147457 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147457() {
    super(1, "11000-01111-11000", Symmetry.DIHEDRAL);
  }
}
