package irvine.oeis.a278;

import irvine.oeis.triangle.Transpose;

/**
 * A278508 Transpose of square array A278507.
 * @author Gregory Morse
 */
public class A278508 extends Transpose {

  /** Construct the sequence. */
  public A278508() {
    super(1, new A278507());
  }
}
