package irvine.oeis.a277;

import irvine.oeis.triangle.Transpose;

/**
 * A277819 Transpose of square array A277820.
 * @author Gregory Morse
 */
public class A277819 extends Transpose {

  /** Construct the sequence. */
  public A277819() {
    super(1, new A277820());
  }
}
