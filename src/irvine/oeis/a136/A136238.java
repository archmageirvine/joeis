package irvine.oeis.a136;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A136238 Matrix cube of triangle W = A136231; also equals P^9, where P = triangle A136220.
 * @author Gregory Morse
 */
public class A136238 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A136238() {
    super(new A136231(), 3);
  }
}
