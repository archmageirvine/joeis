package irvine.oeis.a249;

import irvine.oeis.triangle.Transpose;

/**
 * A249422 Transpose of square array A249421.
 * @author Gregory Morse
 */
public class A249422 extends Transpose {

  /** Construct the sequence. */
  public A249422() {
    super(1, new A249421());
  }
}
