package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147365 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 01110-11111 pattern in any orientation.
 * connected only in a 01110-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147365 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147365() {
    super(1, "01110-11111", Symmetry.DIHEDRAL);
  }
}
