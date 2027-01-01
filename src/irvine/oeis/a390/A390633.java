package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390633 Decimal expansion of the fourth smallest dihedral angle, in radians, in a sphenomegacorona (Johnson solid J_88).
 * @author Gregory Morse
 */
public class A390633 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390633() {
    super(1, Polynomial.create(
      102988225, -5718379440L, 1699340184, 49819609008L, -14991112260L, -182102664240L, 43492752360L,
      365161430448L, -51960351258L, -417343530384L, 28999672488L, 258070583952L, -39626366724L,
      -108235399824L, 27052472664L, 44768589840L, 9685512225L), -0.6875, -0.625);
  }
}
