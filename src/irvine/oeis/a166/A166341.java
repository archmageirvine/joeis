package irvine.oeis.a166;

import irvine.oeis.triangle.EulerOperatorRows;

/**
 * A166341 Triangle T(n, k) = coefficients of ( t(n, x) ) where t(n, x) = (1-x)^(n+1)*p(n, x)/x, p(n, x) = x*D( p(n-1, x) ), with p(1, x) = x/(1-x)^2, p(2, x) = x*(1+x)/(1-x)^3, and p(3, x) = x*(1+10*x+x^2)/(1-x)^4, read by rows.
 * @author Gregory Morse
 */
public class A166341 extends EulerOperatorRows {

  /** Construct the sequence. */
  public A166341() {
    super(10);
  }
}
