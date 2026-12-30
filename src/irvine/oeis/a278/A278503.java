package irvine.oeis.a278;

import irvine.oeis.triangle.Transpose;

/**
 * A278503 Transpose of square array A278505.
 * @author Gregory Morse
 */
public class A278503 extends Transpose {

  /** Construct the sequence. */
  public A278503() {
    super(1, new A278505());
  }
}
