package irvine.oeis.a107;

import irvine.oeis.triangle.LowerMatrixPowerTriangle;

/**
 * A107676 Matrix cube of triangle A107671.
 * @author Gregory Morse
 */
public class A107676 extends LowerMatrixPowerTriangle {

  /** Construct the sequence. */
  public A107676() {
    super(new A107671(), 3);
  }
}
