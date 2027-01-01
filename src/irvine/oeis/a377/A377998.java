package irvine.oeis.a377;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A377998 Decimal expansion of the dihedral angle, in radians, between triangular and pentagonal faces in a snub dodecahedron.
 * @author Gregory Morse
 */
public class A377998 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A377998() {
    super(1, Polynomial.create(43681, 0, -502410, 0, 1768275, 0, -2735100, 0, 2006775, 0, -668250, 0, 91125), -0.90625, -0.875);
  }
}
