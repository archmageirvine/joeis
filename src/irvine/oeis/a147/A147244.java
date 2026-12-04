package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147244 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1101-0111-0010 pattern in any orientation.
 * connected only in a 1101-0111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147244 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147244() {
    super(1, "1101-0111-0010", Symmetry.DIHEDRAL);
  }
}
