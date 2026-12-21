package irvine.oeis.a285;

import irvine.oeis.triangle.Transpose;

/**
 * A285322 Transpose of square array A285321.
 * @author Gregory Morse
 */
public class A285322 extends Transpose {

  /** Construct the sequence. */
  public A285322() {
    super(1, new A285321());
  }
}
