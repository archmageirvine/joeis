package irvine.oeis.a147;

import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A147565 Triangle, T(n, k) = coefficients [x^k]( p(x, n) ), where p(x, n) = (1/2)*( (1+x)^n + 2^n*(1-x)^(n+1)*LerchPhi(x, -n, 1/2) ), read by rows.
 * @author Gregory Morse
 */
public class A147565 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A147565() {
    super(0, 0, n -> combine(binomial(n), affine(n, 2, 1), 1, 1, 2));
  }
}
