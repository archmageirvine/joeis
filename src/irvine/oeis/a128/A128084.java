package irvine.oeis.a128;

import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A128084 Triangle, read by rows of n^2+1 terms, of coefficients of q in the q-analog of the even double factorials: T(n,k) = [q^k] Product_{j=1..n} (1-q^(2j))/(1-q) for n&gt;0, with T(0,0)=1.
 * @author Gregory Morse
 */
public class A128084 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A128084() {
    super(0, 0, n -> product(1, n, k -> geometric(2 * k)));
  }
}
