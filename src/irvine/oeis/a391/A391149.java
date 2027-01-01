package irvine.oeis.a391;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A391149 Decimal expansion of the third largest dihedral angle, in radians, in a disphenocingulum (Johnson solid J_90).
 * @author Gregory Morse
 */
public class A391149 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A391149() {
    super(1, Polynomial.create(
      -20855, 7124, 129922, -79388, -277201, 238728, 209340, -262008, -5913, 96228, -33534, -8748, 6561), -0.875, -0.8125);
  }
}
