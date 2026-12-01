package irvine.oeis.a113;

import irvine.oeis.triangle.ShiftedMatrixPowerTriangle;

/**
 * A113350 Triangle Q, read by rows, such that Q^2 transforms column k of Q^2 into column k+1 of Q^2, so that column k of Q^2 equals column 0 of Q^(2*k+2), where Q^2 denotes the matrix square of Q.
 * @author Gregory Morse
 */
public class A113350 extends ShiftedMatrixPowerTriangle {

  /** Construct the sequence. */
  public A113350() {
    super(2, 2);
  }
}
