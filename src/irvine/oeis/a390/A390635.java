package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390635 Decimal expansion of the fourth largest dihedral angle, in radians, in a sphenomegacorona (Johnson solid J_88).
 * @author Gregory Morse
 */
public class A390635 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390635() {
    super(1, Polynomial.create(
      628084727, -1682111232, -6053222216L, 13449942944L, 27124403828L, -39444878656L, -64954227160L,
      54602911200L, 84252940218L, -39887323776L, -60357254328L, 16044010848L, 23158070100L, -3634549056L,
      -4139676072L, 425152800, 199290375), -0.8125, -0.796875);
  }
}
