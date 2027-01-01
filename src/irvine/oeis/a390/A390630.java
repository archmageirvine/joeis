package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390630 Decimal expansion of the smallest dihedral angle, in radians, in a sphenomegacorona (Johnson solid J_88).
 * @author Gregory Morse
 */
public class A390630 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390630() {
    super(1, Polynomial.create(
      49, 560, 1480, -5232, -31492, -23504, 114552, 138128, -348154, -551152, 480632, 1002032, -172996,
      -622960, 41416, 101040, 11025), 0.25, 0.5);
  }
}
