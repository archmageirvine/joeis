package irvine.oeis.a147;

import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A147566 Triangle, T(n, k) = coefficients [x^k]( p(x,n) ), where p(x, n) = (x+1)^n for n &lt; 2, otherwise (x+1)^n + x*((1+x)^(n-2) + 2^(n-2)*(1-x)^(n-1)*LerchPhi(x, 2-n, 1/2)), read by rows.
 * @author Gregory Morse
 */
public class A147566 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A147566() {
    super(0, 0, n -> n < 2 ? binomial(n) : combine(binomial(n), product(new Z[] {Z.ZERO, Z.ONE},
      combine(binomial(n - 2), affine(n - 2, 2, 1), 1, 1, 1)), 1, 1, 1));
  }
}
