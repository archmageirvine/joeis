package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147441 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1010-1111-1010 pattern in any orientation.
 * connected only in a 1010-1111-1010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147441 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147441() {
    super(1, "1010-1111-1010", Symmetry.DIHEDRAL);
  }
}
