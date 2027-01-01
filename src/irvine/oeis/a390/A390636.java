package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390636 Decimal expansion of the third largest dihedral angle, in radians, in a sphenomegacorona (Johnson solid J_88).
 * @author Gregory Morse
 */
public class A390636 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390636() {
    super(1, Polynomial.create(
      135424, 0, -8343552, 0, 173804544, 0, -1938705408, 0, 13757610240L, 0, -67876517376L, 0,
      246022126848L, 0, -680047964928L, 0, 1465396725600L, 0, -2476472859648L, 0, 3255910841664L, 0,
      -3268835486784L, 0, 2438276817168L, 0, -1299385999584L, 0, 465210696816L, 0, -99868392720L, 0,
      9685512225L), -0.90625, -0.875);
  }
}
