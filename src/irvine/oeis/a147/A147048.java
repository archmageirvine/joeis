package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147048 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 0100-1100-0111-0010 pattern in any orientation.
 * connected only in a 0100-1100-0111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147048 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147048() {
    super(1, "0100-1100-0111-0010", Symmetry.DIHEDRAL);
  }
}
