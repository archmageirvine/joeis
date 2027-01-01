package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390174 Decimal expansion of the smallest dihedral angle, in radians, in a snub square antiprism (Johnson solid J_85).
 * @author Gregory Morse
 */
public class A390174 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390174() {
    super(1, Polynomial.create(2297, 558, -11565, 5940, 9315, -7290, 729), -0.5, 0.0);
  }
}
