package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147080 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 10000-11111-10000 pattern in any orientation.
 * connected only in a 10000-11111-10000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147080 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147080() {
    super(1, "10000-11111-10000", Symmetry.DIHEDRAL);
  }
}
