package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146418 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1000-1111-1000 pattern in any orientation.
 * connected only in a 1000-1111-1000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146418 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146418() {
    super(1, "1000-1111-1000", Symmetry.DIHEDRAL);
  }
}
