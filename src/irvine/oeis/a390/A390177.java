package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390177 Decimal expansion of the largest dihedral angle, in radians, in a snub square antiprism (Johnson solid J_85).
 * @author Gregory Morse
 */
public class A390177 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390177() {
    super(1, Polynomial.create(21001, 606, -45369, -10044, 23895, 10206, 729), -0.96875, -0.9375);
  }
}
