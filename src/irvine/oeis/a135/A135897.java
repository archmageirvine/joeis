package irvine.oeis.a135;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A135897 Triangle, read by rows, equal to R^4, the matrix 4th power of R = A135894.
 * @author Gregory Morse
 */
public class A135897 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A135897() {
    super(new A135894(), 4);
  }
}
