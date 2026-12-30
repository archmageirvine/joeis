package irvine.oeis.a262;

import irvine.oeis.triangle.Transpose;

/**
 * A262899 Transpose of square array A262898.
 * @author Gregory Morse
 */
public class A262899 extends Transpose {

  /** Construct the sequence. */
  public A262899() {
    super(1, new A262898());
  }
}
