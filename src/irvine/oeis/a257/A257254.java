package irvine.oeis.a257;

import irvine.oeis.triangle.Transpose;

/**
 * A257254 Transpose of square array A257253.
 * @author Gregory Morse
 */
public class A257254 extends Transpose {

  /** Construct the sequence. */
  public A257254() {
    super(1, new A257253());
  }
}
