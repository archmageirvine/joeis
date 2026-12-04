package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147128 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1000-1000-1111-1000 pattern in any orientation.
 * connected only in a 1000-1000-1111-1000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147128 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147128() {
    super(1, "1000-1000-1111-1000", Symmetry.DIHEDRAL);
  }
}
