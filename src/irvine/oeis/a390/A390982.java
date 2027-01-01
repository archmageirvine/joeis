package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390982 Decimal expansion of the largest dihedral angle, in radians, in a hebesphenomegacorona (Johnson solid J_89).
 * @author Gregory Morse
 */
public class A390982 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390982() {
    super(1, Polynomial.create(25, 1786, -1499, -1896, -3942, -5076, 18954, 9720, -19683, -4374, 6561), -0.9375, -0.875);
  }
}
