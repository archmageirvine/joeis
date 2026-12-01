package irvine.oeis.a113;

import irvine.oeis.triangle.ShiftedMatrixPowerTriangle;

/**
 * A113381 Triangle Q, read by rows, such that Q^3 transforms column k of Q^2 into column k+1 of Q^2, so that column k of Q^2 equals column 0 of Q^(3*k+2), where Q^3 denotes the matrix cube of Q.
 * @author Gregory Morse
 */
public class A113381 extends ShiftedMatrixPowerTriangle {

  /** Construct the sequence. */
  public A113381() {
    super(3, 2);
  }
}
