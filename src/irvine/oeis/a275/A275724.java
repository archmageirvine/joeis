package irvine.oeis.a275;

import irvine.oeis.triangle.Transpose;

/**
 * A275724 Transpose of square array A275723.
 * @author Gregory Morse
 */
public class A275724 extends Transpose {

  /** Construct the sequence. */
  public A275724() {
    super(1, new A275723());
  }
}
