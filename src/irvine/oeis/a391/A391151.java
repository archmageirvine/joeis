package irvine.oeis.a391;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A391151 Decimal expansion of the largest dihedral angle, in radians, in a disphenocingulum (Johnson solid J_90).
 * @author Gregory Morse
 */
public class A391151 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A391151() {
    super(1, Polynomial.create(
      4230439312L, 93361440, -33079140936L, 31331885832L, 45252569457L, -69628319928L, -5340446964L,
      47477198088L, -17866980810L, -7941066984L, 6992582580L, -1641089808, 119574225), -0.984375, -0.96875);
  }
}
