package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390427 Decimal expansion of the second largest dihedral angle, in radians, in an augmented sphenocorona (Johnson solid J_87).
 * @author Gregory Morse
 */
public class A390427 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390427() {
    super(1, Polynomial.create(-5888, 23552, -12800, -34560, 14304, 31680, -6048, -19440, 18225), -0.96875, -0.9375);
  }
}
