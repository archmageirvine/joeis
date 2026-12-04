package irvine.oeis.a105;

import irvine.oeis.triangle.LowerMatrixPowerTriangle;

/**
 * A105539 Matrix cube of triangle A105535 and, in this flattened form as read by rows, also equals diagonal 2 of A105535.
 * A105535.
 * @author Gregory Morse
 */
public class A105539 extends LowerMatrixPowerTriangle {

  /** Construct the sequence. */
  public A105539() {
    super(new A105535(), 3);
  }
}
