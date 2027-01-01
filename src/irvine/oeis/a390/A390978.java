package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390978 Decimal expansion of the fourth smallest dihedral angle, in radians, in a hebesphenomegacorona (Johnson solid J_89).
 * @author Gregory Morse
 */
public class A390978 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390978() {
    super(1, Polynomial.create(
      1048576, 0, -11534336, 0, 49807360, 0, -105971712, 0, 111532032, 0, -58696704, 0, 79688448, 0,
      -200232000, 0, 235415241, 0, -127930752, 0, 26873856), -0.703125, -0.6875);
  }
}
