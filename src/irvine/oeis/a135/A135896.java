package irvine.oeis.a135;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A135896 Triangle, read by rows, equal to R^3, the matrix cube of R = A135894.
 * @author Gregory Morse
 */
public class A135896 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A135896() {
    super(new A135894(), 3);
  }
}
