package irvine.oeis.a391;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A391150 Decimal expansion of the second largest dihedral angle, in radians, in a disphenocingulum (Johnson solid J_90).
 * @author Gregory Morse
 */
public class A391150 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A391150() {
    super(1, Polynomial.create(
      12633595858129L, 0, -102010884561792L, 0, 2926005117403248L, 0, -34188564569482944L, 0,
      142294272721388640L, 0, -292618531512025344L, 0, 336405217341259008L, 0, -225204354450994176L, 0,
      88020632130289920L, 0, -20265400532643840L, 0, 2970831415173120L, 0, -258532084482048L, 0,
      7836416409600L), -0.9375, -0.875);
  }
}
