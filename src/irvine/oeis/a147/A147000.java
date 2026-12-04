package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147000 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 00100-00100-11111 pattern in any orientation.
 * connected only in a 00100-00100-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147000 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147000() {
    super(1, "00100-00100-11111", Symmetry.DIHEDRAL);
  }
}
