package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390975 Decimal expansion of the smallest dihedral angle, in radians, in a hebesphenomegacorona (Johnson solid J_89).
 * @author Gregory Morse
 */
public class A390975 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390975() {
    super(1, Polynomial.create(-47, -494, -1119, 1808, 2128, -13696, 6112, 39680, -25600, -35328, 26880), -0.21875, -0.203125);
  }
}
