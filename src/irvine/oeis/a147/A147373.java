package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147373 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 0111-1100-0111 pattern in any orientation.
 * connected only in a 0111-1100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147373 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147373() {
    super(1, "0111-1100-0111", Symmetry.DIHEDRAL);
  }
}
