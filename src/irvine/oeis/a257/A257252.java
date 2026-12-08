package irvine.oeis.a257;

import irvine.oeis.triangle.Transpose;

/**
 * A257252 Transpose of square array A257251.
 * @author Gregory Morse
 */
public class A257252 extends Transpose {

  /** Construct the sequence. */
  public A257252() {
    super(1, new A257251());
  }
}
