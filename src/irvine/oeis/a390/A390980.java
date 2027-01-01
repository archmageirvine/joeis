package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390980 Decimal expansion of the third largest dihedral angle, in radians, in a hebesphenomegacorona (Johnson solid J_89).
 * @author Gregory Morse
 */
public class A390980 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390980() {
    super(1, Polynomial.create(
      1447696345, -6491462808L, 9879936732L, 7918767576L, -45958231818L, -5635047528L, 34091069724L,
      3069060840L, 1154060217, -18895680, 544195584), -0.875, -0.75);
  }
}
