package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147016 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 01000-11111-00010 pattern in any orientation.
 * connected only in a 01000-11111-00010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147016 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147016() {
    super(1, "01000-11111-00010", Symmetry.DIHEDRAL);
  }
}
