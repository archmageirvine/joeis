package irvine.oeis.a257;

import irvine.oeis.triangle.Transpose;

/**
 * A257514 Transpose of square array A257513.
 * @author Gregory Morse
 */
public class A257514 extends Transpose {

  /** Construct the sequence. */
  public A257514() {
    super(1, new A257513());
  }
}
