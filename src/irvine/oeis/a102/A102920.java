package irvine.oeis.a102;

import irvine.oeis.triangle.LowerMatrixPowerTriangle;

/**
 * A102920 Triangular matrix, read by rows, equal to the matrix square of A102098.
 * @author Gregory Morse
 */
public class A102920 extends LowerMatrixPowerTriangle {

  /** Construct the sequence. */
  public A102920() {
    super(new A102098(), 2);
  }
}
