package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146631 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1010-1111-0010 pattern in any orientation.
 * connected only in a 1010-1111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146631 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146631() {
    super(1, "1010-1111-0010", Symmetry.DIHEDRAL);
  }
}
