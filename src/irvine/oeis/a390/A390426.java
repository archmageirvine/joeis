package irvine.oeis.a390;

import irvine.math.cr.CR;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390426 Decimal expansion of the fourth largest dihedral angle, in radians, in an augmented sphenocorona (Johnson solid J_87).
 * @author Gregory Morse
 */
public class A390426 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390426() {
    super(1, CR.TWO.subtract(CR.SIX.sqrt()).subtract(CR.ONE.add(CR.valueOf(24).sqrt()).sqrt().multiply(2)).divide(6));
  }
}
