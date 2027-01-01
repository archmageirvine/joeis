package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390976 Decimal expansion of the second smallest dihedral angle, in radians, in a hebesphenomegacorona (Johnson solid J_89).
 * @author Gregory Morse
 */
public class A390976 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390976() {
    super(1, Polynomial.create(
      -183674159, -572579022, 1576540485, 842344920, -10142162766L, 7356384684L, 13051469250L, -8402541480L,
      -3664731843L, 1853784306, 651015225), -0.375, -0.34375);
  }
}
