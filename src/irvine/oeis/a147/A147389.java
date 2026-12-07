package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147389 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 10001-11111-00100 pattern in any orientation.
 * connected only in a 10001-11111-00100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147389 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147389() {
    super(1, "10001-11111-00100", Symmetry.DIHEDRAL);
  }
}
