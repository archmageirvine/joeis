package irvine.oeis.a277;

import irvine.oeis.triangle.Transpose;

/**
 * A277809 Transpose of square array A277810.
 * @author Gregory Morse
 */
public class A277809 extends Transpose {

  /** Construct the sequence. */
  public A277809() {
    super(1, new A277810());
  }
}
