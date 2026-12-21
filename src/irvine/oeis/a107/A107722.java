package irvine.oeis.a107;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A107722 Matrix square of triangle A107721, read by rows.
 * @author Gregory Morse
 */
public class A107722 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A107722() {
    super(new A107719(), 2);
  }
}
