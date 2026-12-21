package irvine.oeis.a107;

import irvine.oeis.triangle.LowerMatrixPowerTriangle;

/**
 * A107670 Matrix square of triangle A107667.
 * @author Gregory Morse
 */
public class A107670 extends LowerMatrixPowerTriangle {

  /** Construct the sequence. */
  public A107670() {
    super(new A107667(), 2);
  }
}
