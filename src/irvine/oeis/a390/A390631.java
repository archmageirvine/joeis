package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390631 Decimal expansion of the second smallest dihedral angle, in radians, in a sphenomegacorona (Johnson solid J_88).
 * @author Gregory Morse
 */
public class A390631 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390631() {
    super(1, Polynomial.create(
      358379590225L, -4570448236560L, -27672129676296L, -38666797214256L, 1271297267676L, -35636233431312L,
      -176108527200312L, 10826887562064L, 559684281186342L, 636092644840272L, 52863983353800L,
      -314283025881360L, -158544634097700L, 28727379125712L, 38493602358264L, 8330401447920L, 474590099025L), 0.0, 0.5);
  }
}
