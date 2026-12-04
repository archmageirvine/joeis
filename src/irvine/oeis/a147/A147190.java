package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147190 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 11000-01110-00011 pattern in any orientation.
 * connected only in a 11000-01110-00011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147190 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147190() {
    super(1, "11000-01110-00011", Symmetry.DIHEDRAL);
  }
}
