package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390977 Decimal expansion of the third smallest dihedral angle, in radians, in a hebesphenomegacorona (Johnson solid J_89).
 * @author Gregory Morse
 */
public class A390977 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390977() {
    super(1, Polynomial.create(
      -97319, -259994, -42827, 150408, 355554, 1552932, 521154, -2466936, -1343547, 1089126, 688905), -0.625, -0.609375);
  }
}
