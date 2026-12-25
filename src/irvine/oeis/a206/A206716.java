package irvine.oeis.a206;

import irvine.oeis.base.BinaryPolynomialFilter;

/**
 * A206716 (1/5)A206715.
 * @author Gregory Morse
 */
public class A206716 extends BinaryPolynomialFilter {

  /** Construct the sequence. */
  public A206716() {
    super(false, Test.IMAGINARY, 5, 5);
  }
}
