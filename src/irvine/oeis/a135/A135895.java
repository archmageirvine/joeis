package irvine.oeis.a135;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A135895 Triangle, read by rows, equal to R^2, the matrix square of R = A135894.
 * @author Gregory Morse
 */
public class A135895 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A135895() {
    super(new A135894(), 2);
  }
}
