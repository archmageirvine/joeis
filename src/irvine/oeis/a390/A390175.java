package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390175 Decimal expansion of the second smallest dihedral angle, in radians, in a snub square antiprism (Johnson solid J_85).
 * @author Gregory Morse
 */
public class A390175 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390175() {
    super(1, Polynomial.create(1, -246, 367, 492, -513, -54, 81), -0.875, -0.75);
  }
}
