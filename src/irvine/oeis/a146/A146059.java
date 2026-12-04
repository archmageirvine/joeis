package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146059 Number of n X n binary arrays symmetric about the diagonal and under 90 degree rotation with all ones connected only in a 2X3 U in any orientation.
 * connected only in a 2X3 U in any orientation.
 * @author Gregory Morse
 */
public class A146059 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146059() {
    super(1, "101-111", Symmetry.DIHEDRAL);
  }
}
