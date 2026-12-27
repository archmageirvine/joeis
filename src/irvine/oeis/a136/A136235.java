package irvine.oeis.a136;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A136235 Matrix square of triangle W = A136231; also equals P^6, where P = triangle A136220.
 * @author Gregory Morse
 */
public class A136235 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A136235() {
    super(new A136231(), 2);
  }
}
