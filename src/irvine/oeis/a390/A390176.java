package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390176 Decimal expansion of the second largest dihedral angle, in radians, in a snub square antiprism (Johnson solid J_85).
 * @author Gregory Morse
 */
public class A390176 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390176() {
    super(1, Polynomial.create(36481, 0, -182238, 0, 341271, 0, -294948, 0, 116559, 0, -17982, 0, 729), -0.875, -0.8125);
  }
}
