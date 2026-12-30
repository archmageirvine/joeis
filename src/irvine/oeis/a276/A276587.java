package irvine.oeis.a276;

import irvine.oeis.triangle.Transpose;

/**
 * A276587 Transpose of square array A276586.
 * @author Gregory Morse
 */
public class A276587 extends Transpose {

  /** Construct the sequence. */
  public A276587() {
    super(0, new A276586());
  }
}
