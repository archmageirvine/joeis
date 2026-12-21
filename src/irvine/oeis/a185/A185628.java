package irvine.oeis.a185;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A185628 Triangle, read by rows, equal to the matrix cube of triangle A185620.
 * @author Gregory Morse
 */
public class A185628 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A185628() {
    super(new A185620(), 3);
  }
}
