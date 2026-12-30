package irvine.oeis.a276;

import irvine.oeis.triangle.Transpose;

/**
 * A276619 Transpose of square array A276620.
 * @author Gregory Morse
 */
public class A276619 extends Transpose {

  /** Construct the sequence. */
  public A276619() {
    super(1, new A276620());
  }
}
