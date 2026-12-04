package irvine.oeis.a105;

import irvine.oeis.triangle.LowerMatrixPowerTriangle;

/**
 * A105537 Matrix square of triangle A105535 and, in this flattened form as read by rows, also equals diagonal 1 of A105535.
 * A105535.
 * @author Gregory Morse
 */
public class A105537 extends LowerMatrixPowerTriangle {

  /** Construct the sequence. */
  public A105537() {
    super(new A105535(), 2);
  }
}
