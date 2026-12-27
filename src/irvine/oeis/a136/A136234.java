package irvine.oeis.a136;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A136234 Matrix square of triangle V = A136230, read by rows.
 * @author Gregory Morse
 */
public class A136234 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A136234() {
    super(new A136230(), 2);
  }
}
