package irvine.oeis.a391;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A391146 Decimal expansion of the second smallest dihedral angle, in radians, in a disphenocingulum (Johnson solid J_90).
 * @author Gregory Morse
 */
public class A391146 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A391146() {
    super(1, Polynomial.create(
      135375265, 580836204, 612044658, -706449060, -2042658081, -1588339368, -96884100, 1155453336,
      1478160495, 814167612, 194743602, 17714700, 531441), -0.75, -0.5);
  }
}
