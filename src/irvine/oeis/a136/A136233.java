package irvine.oeis.a136;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A136233 Matrix square of triangle U = A136228, read by rows.
 * @author Gregory Morse
 */
public class A136233 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A136233() {
    super(new A136228(), 2);
  }
}
