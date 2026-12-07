package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146394 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 1000-1100-0111 pattern in any orientation.
 * connected only in a 1000-1100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146394 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146394() {
    super(1, "1000-1100-0111", Symmetry.DIHEDRAL);
  }
}
