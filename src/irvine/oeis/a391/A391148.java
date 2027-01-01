package irvine.oeis.a391;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A391148 Decimal expansion of the fourth largest dihedral angle, in radians, in a disphenocingulum (Johnson solid J_90).
 * @author Gregory Morse
 */
public class A391148 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A391148() {
    super(1, Polynomial.create(
      126877696, 0, -2109210624, 0, 14865629184L, 0, -59995938816L, 0, 155839852800L, 0, -275431891968L, 0,
      339776052480L, 0, -294170745600L, 0, 176524912224L, 0, -70928084160L, 0, 17789337936L, 0,
      -2406364848L, 0, 119574225), -0.75, -0.5);
  }
}
