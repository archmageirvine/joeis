package irvine.oeis.a113;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A113988 Triangle, read by rows, equal to the matrix square of A113983.
 * @author Gregory Morse
 */
public class A113988 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A113988() {
    super(new A113983(), 2);
  }
}
