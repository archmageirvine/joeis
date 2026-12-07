package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147472 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1100-1111-0100-0100 pattern in any orientation.
 * connected only in a 1100-1111-0100-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147472 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147472() {
    super(1, "1100-1111-0100-0100", Symmetry.DIHEDRAL);
  }
}
