package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390428 Decimal expansion of the largest dihedral angle, in radians, in an augmented sphenocorona (Johnson solid J_87).
 * @author Gregory Morse
 */
public class A390428 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390428() {
    super(1, Polynomial.create(
      4722438400L, 0, -5961927951360L, 0, 39304325005056L, 0, -61482113793792L, 0, 34091909096544L, 0,
      -15859963643328L, 0, 9390141912816L, 0, 408815910000L, 0, 207594140625L), -0.9921875, -0.984375);
  }
}
