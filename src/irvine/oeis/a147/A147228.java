package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147228 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 11011-01110 pattern in any orientation.
 * connected only in a 11011-01110 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147228 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147228() {
    super(1, "11011-01110", Symmetry.DIHEDRAL);
  }
}
