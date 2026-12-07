package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146687 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1100-1000-1111 pattern in any orientation.
 * connected only in a 1100-1000-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146687 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146687() {
    super(1, "1100-1000-1111", Symmetry.DIHEDRAL);
  }
}
