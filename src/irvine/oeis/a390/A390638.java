package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390638 Decimal expansion of the largest dihedral angle, in radians, in a sphenomegacorona (Johnson solid J_88).
 * @author Gregory Morse
 */
public class A390638 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390638() {
    super(1, Polynomial.create(
      -4375, 15000, 52560, -173520, -64364, 347416, -71392, 348720, -609066, -1075032, 1862352, 307152,
      -1641708, 542376, 419904, -314928, 59049), -0.9921875, -0.984375);
  }
}
