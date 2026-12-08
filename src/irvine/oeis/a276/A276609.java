package irvine.oeis.a276;

import irvine.oeis.triangle.Transpose;

/**
 * A276609 Transpose of square array A276610.
 * @author Gregory Morse
 */
public class A276609 extends Transpose {

  /** Construct the sequence. */
  public A276609() {
    super(1, new A276610());
  }
}
