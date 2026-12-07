package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147449 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 11000-01100-00110-00011 pattern in any orientation.
 * connected only in a 11000-01100-00110-00011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147449 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147449() {
    super(1, "11000-01100-00110-00011", Symmetry.DIHEDRAL);
  }
}
