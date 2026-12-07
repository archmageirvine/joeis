package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147502 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1110-0110-0111 pattern in any orientation.
 * connected only in a 1110-0110-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147502 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147502() {
    super(1, "1110-0110-0111", Symmetry.DIHEDRAL);
  }
}
