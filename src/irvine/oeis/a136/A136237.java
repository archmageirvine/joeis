package irvine.oeis.a136;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A136237 Matrix cube of triangle V = A136230, read by rows.
 * @author Gregory Morse
 */
public class A136237 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A136237() {
    super(new A136230(), 3);
  }
}
