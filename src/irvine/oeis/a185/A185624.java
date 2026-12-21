package irvine.oeis.a185;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A185624 Triangle, read by rows, equal to the matrix square of triangle A185620.
 * @author Gregory Morse
 */
public class A185624 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A185624() {
    super(new A185620(), 2);
  }
}
