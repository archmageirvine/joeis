package irvine.oeis.a136;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A136236 Matrix cube of triangle U = A136228, read by rows.
 * @author Gregory Morse
 */
public class A136236 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A136236() {
    super(new A136228(), 3);
  }
}
