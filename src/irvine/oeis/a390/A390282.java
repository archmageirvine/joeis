package irvine.oeis.a390;

import irvine.math.cr.CR;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390282 Decimal expansion of the second smallest dihedral angle, in radians, in a sphenocorona (Johnson solid J_86).
 * @author Gregory Morse
 */
public class A390282 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390282() {
    super(1, CR.valueOf(298).subtract(CR.SIX.sqrt().multiply(72)).subtract(CR.valueOf(538).add(CR.SIX.sqrt().multiply(18)).sqrt().multiply(4)).sqrt().negate().divide(15));
  }
}
