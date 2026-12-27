package irvine.oeis.a136;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A136225 Matrix square of triangle A136220, read by rows.
 * @author Gregory Morse
 */
public class A136225 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A136225() {
    super(new A136220(), 2);
  }
}
