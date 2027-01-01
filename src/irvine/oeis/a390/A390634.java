package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390634 Decimal expansion of the fifth largest dihedral angle, in radians, in a sphenomegacorona (Johnson solid J_88).
 * @author Gregory Morse
 */
public class A390634 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390634() {
    super(1, Polynomial.create(
      2655031729L, 0, -160807989744L, 0, 2303754089616L, 0, -13684531014432L, 0, 42113235752208L, 0,
      -74243471510592L, 0, 81074000049984L, 0, -67363076805120L, 0, 65116400118624L, 0, -72739172102400L, 0,
      65677619660544L, 0, -42424671435264L, 0, 19328874801408L, 0, -6159749815296L, 0, 1327293029376L, 0,
      -176319369216L, 0, 11019960576L), -0.75, -0.6875);
  }
}
