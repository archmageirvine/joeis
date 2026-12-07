package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147236 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1101-0111-0001 pattern in any orientation.
 * connected only in a 1101-0111-0001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147236 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147236() {
    super(1, "1101-0111-0001", Symmetry.DIHEDRAL);
  }
}
