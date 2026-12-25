package irvine.oeis.a128;

import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A128596 Triangle, read by rows, of coefficients of q^(nk) in the q-analog of the even double factorials: T(n,k) = [q^(nk)] Product_{j=1..n} (1-q^(2j))/(1-q) for n&gt;0, with T(0,0)=1.
 * @author Gregory Morse
 */
public class A128596 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A128596() {
    super(0, 0, n -> A128592.sample(n, false));
  }
}
