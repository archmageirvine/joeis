package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390979 Decimal expansion of the fourth largest dihedral angle, in radians, in a hebesphenomegacorona (Johnson solid J_89).
 * @author Gregory Morse
 */
public class A390979 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390979() {
    super(1, Polynomial.create(
      -14759, -44576, 109452, 438248, 318294, -278280, -588708, -329832, 125145, 262440, 104976), -0.78125, -0.75);
  }
}
