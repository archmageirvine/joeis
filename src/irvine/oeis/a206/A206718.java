package irvine.oeis.a206;

import irvine.oeis.base.BinaryPolynomialFilter;

/**
 * A206718 (1/7)*A206717.
 * @author Gregory Morse
 */
public class A206718 extends BinaryPolynomialFilter {

  /** Construct the sequence. */
  public A206718() {
    super(false, Test.CUBIC_ROOT, 7, 7);
  }
}
