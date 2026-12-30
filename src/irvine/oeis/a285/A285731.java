package irvine.oeis.a285;

import irvine.oeis.triangle.Transpose;

/**
 * A285731 Transpose of square array A285730.
 * @author Gregory Morse
 */
public class A285731 extends Transpose {

  /** Construct the sequence. */
  public A285731() {
    super(1, new A285730());
  }
}
