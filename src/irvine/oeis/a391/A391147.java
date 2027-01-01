package irvine.oeis.a391;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A391147 Decimal expansion of the third smallest dihedral angle, in radians, in a disphenocingulum (Johnson solid J_90).
 * @author Gregory Morse
 */
public class A391147 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A391147() {
    super(1, Polynomial.create(
      -39815, -495596, -653438, 1878564, 4074471, -522072, -5492772, -1246104, 3206871, 726084, -826686,
      -78732, 59049), -0.71875, -0.6875);
  }
}
