package irvine.oeis.a265;

import irvine.oeis.triangle.Transpose;

/**
 * A265347 Transpose of square array A265345.
 * @author Gregory Morse
 */
public class A265347 extends Transpose {

  /** Construct the sequence. */
  public A265347() {
    super(1, new A265345());
  }
}
