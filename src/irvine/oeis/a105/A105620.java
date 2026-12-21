package irvine.oeis.a105;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A105620 Matrix inverse square-root of triangle A105615.
 * @author Gregory Morse
 */
public class A105620 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A105620() {
    super(new A105623(), -1);
  }
}
