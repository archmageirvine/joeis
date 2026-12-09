package irvine.oeis.a215;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A215911 G.f.: exp( Sum_{n&gt;=1} A215910(n)*x^n/n ), where A215910(n) equals the sum of the n-th power of multinomial coefficients in row n of triangle A036038.
 * multinomial coefficients in row n of triangle A036038.
 * @author Gregory Morse
 */
public class A215911 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A215911() {
    super(new A215910().skip(1));
  }
}
