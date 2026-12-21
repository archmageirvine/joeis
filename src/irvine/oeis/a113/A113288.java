package irvine.oeis.a113;

import irvine.oeis.triangle.Triangle;
import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A113288 Matrix inverse of triangle A113287.
 * @author Gregory Morse
 */
public class A113288 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A113288() {
    super(Triangle.asTriangle(new A113287()), -1);
  }
}
