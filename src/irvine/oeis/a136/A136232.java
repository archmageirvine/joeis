package irvine.oeis.a136;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A136232 Triangle, read by rows, equal to the matrix 4th power of triangle A136220.
 * @author Gregory Morse
 */
public class A136232 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A136232() {
    super(new A136220(), 4);
  }
}
