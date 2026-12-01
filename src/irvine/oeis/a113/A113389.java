package irvine.oeis.a113;

import irvine.oeis.triangle.ShiftedMatrixPowerTriangle;

/**
 * A113389 Triangle R, read by rows, such that R^3 transforms column k of R^3 into column k+1 of R^3, so that column k of R^3 equals column 0 of R^(3*k+3), where R^3 denotes the matrix cube of R.
 * @author Gregory Morse
 */
public class A113389 extends ShiftedMatrixPowerTriangle {

  /** Construct the sequence. */
  public A113389() {
    super(3, 3);
  }
}
