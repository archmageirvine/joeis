package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390981 Decimal expansion of the second largest dihedral angle, in radians, in a hebesphenomegacorona (Johnson solid J_89).
 * @author Gregory Morse
 */
public class A390981 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390981() {
    super(1, Polynomial.create(
      454030864, 0, 5975898216L, 0, 10976741577L, 0, -186535326816L, 0, 544315308480L, 0, -791487687168L, 0,
      693728810496L, 0, -394705281024L, 0, 146946244608L, 0, -33538572288L, 0, 3869835264L), -0.90625, -0.875);
  }
}
