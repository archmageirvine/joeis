package irvine.oeis.a128;

import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A128080 Triangle, read by rows of n(n-1)+1 terms, of coefficients of q in the q-analog of the odd double factorials: T(n,k) = [q^k] Product_{j=1..n} (1-q^(2j-1))/(1-q) for n&gt;0, with T(0,0)=1.
 * @author Gregory Morse
 */
public class A128080 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A128080() {
    super(0, 0, n -> product(1, n, k -> geometric(2 * k - 1)));
  }
}
