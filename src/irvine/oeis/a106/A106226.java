package irvine.oeis.a106;

import irvine.oeis.transform.GreedyConvolutionPower;

/**
 * A106226 Coefficients of g.f. A(x) where 0 &lt;= a(n) &lt;= 6 for all n&gt;1, with initial terms {1,7}, such that A(x)^(1/7) consists entirely of integer coefficients.
 * @author Gregory Morse
 */
public class A106226 extends GreedyConvolutionPower {
  /** Construct the sequence. */
  public A106226() {
    super(7, 0, false);
  }
}
