package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147252 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 11100-00100-00111 pattern in any orientation.
 * connected only in a 11100-00100-00111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147252 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147252() {
    super(1, "11100-00100-00111", Symmetry.DIHEDRAL);
  }
}
