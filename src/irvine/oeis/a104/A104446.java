package irvine.oeis.a104;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A104446 Square of triangular matrix A104445, read by rows, where X=A104445 satisfies: SHIFT_LEFT_UP(X) = X^2 - X + I.
 * @author Gregory Morse
 */
public class A104446 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A104446() {
    super(new A104445(), 2);
  }
}
