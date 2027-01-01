package irvine.oeis.a378;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A378827 Decimal expansion of the dihedral angle, in radians, between any two adjacent faces in a pentagonal icositetrahedron.
 * @author Gregory Morse
 */
public class A378827 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A378827() {
    super(1, Polynomial.create(1, -3, -1, 7), -0.75, -0.5);
  }
}
