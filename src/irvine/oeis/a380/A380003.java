package irvine.oeis.a380;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A380003 Decimal expansion of acute vertex angle, in radians, in a pentagonal hexecontahedron face.
 * @author Gregory Morse
 */
public class A380003 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A380003() {
    super(1, Polynomial.create(-31, -128, 168, 888, 384, -384, 64), 0.25, 0.5);
  }
}
