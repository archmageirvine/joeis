package irvine.oeis.a380;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A380004 Decimal expansion of obtuse vertex angles, in radians, in a pentagonal hexecontahedron face.
 * @author Gregory Morse
 */
public class A380004 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A380004() {
    super(1, Polynomial.create(1, 0, -24, 24, 64, -128, 64), -0.5, -0.375);
  }
}
