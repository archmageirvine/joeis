package irvine.oeis.a391;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A391145 Decimal expansion of the smallest dihedral angle, in radians, in a disphenocingulum (Johnson solid J_90).
 * @author Gregory Morse
 */
public class A391145 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A391145() {
    super(1, Polynomial.create(16, 192, 800, 1280, -440, -2768, -1368, -2320, -911, 3416, 2264, 352, 16), -0.25, 0.0);
  }
}
