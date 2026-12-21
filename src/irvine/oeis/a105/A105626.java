package irvine.oeis.a105;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A105626 Triangular matrix T, read by rows, that satisfies T^2 = A105615^3; also equals the matrix cube of triangle A105623.
 * @author Gregory Morse
 */
public class A105626 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A105626() {
    super(new A105623(), 3);
  }
}
