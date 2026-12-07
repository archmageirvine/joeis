package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147024 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 01000-11111-01000 pattern in any orientation.
 * connected only in a 01000-11111-01000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147024 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147024() {
    super(1, "01000-11111-01000", Symmetry.DIHEDRAL);
  }
}
