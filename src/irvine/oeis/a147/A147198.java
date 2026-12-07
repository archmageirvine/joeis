package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147198 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1100-0100-0111-0001 pattern in any orientation.
 * connected only in a 1100-0100-0111-0001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147198 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147198() {
    super(1, "1100-0100-0111-0001", Symmetry.DIHEDRAL);
  }
}
