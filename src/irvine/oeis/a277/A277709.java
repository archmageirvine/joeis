package irvine.oeis.a277;

import irvine.oeis.triangle.Transpose;

/**
 * A277709 Transpose of square array A277710.
 * @author Gregory Morse
 */
public class A277709 extends Transpose {

  /** Construct the sequence. */
  public A277709() {
    super(1, new A277710());
  }
}
