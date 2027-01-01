package irvine.oeis.a383;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A383861 Central angle of the solution of the Tammes problem for 24 points on the sphere (in radians).
 * @author Gregory Morse
 */
public class A383861 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A383861() {
    super(0, Polynomial.create(-1, -3, 1, 7), 0.5, 0.75);
  }
}
