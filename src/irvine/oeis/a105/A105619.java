package irvine.oeis.a105;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A105619 Matrix inverse of triangle A105615.
 * @author Gregory Morse
 */
public class A105619 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A105619() {
    super(new A105615(), -1);
  }
}
