package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146615 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1000-1111-0110 pattern in any orientation.
 * connected only in a 1000-1111-0110 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146615 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146615() {
    super(1, "1000-1111-0110", Symmetry.DIHEDRAL);
  }
}
