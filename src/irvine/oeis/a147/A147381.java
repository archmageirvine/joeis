package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147381 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 10000-11100-00111-00001 pattern in any orientation.
 * connected only in a 10000-11100-00111-00001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147381 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147381() {
    super(1, "10000-11100-00111-00001", Symmetry.DIHEDRAL);
  }
}
