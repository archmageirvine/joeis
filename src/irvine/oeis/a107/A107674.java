package irvine.oeis.a107;

import irvine.oeis.triangle.LowerMatrixPowerTriangle;

/**
 * A107674 Matrix square of triangle A107671.
 * @author Gregory Morse
 */
public class A107674 extends LowerMatrixPowerTriangle {

  /** Construct the sequence. */
  public A107674() {
    super(new A107671(), 2);
  }
}
