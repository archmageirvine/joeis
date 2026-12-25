package irvine.oeis.a106;

import irvine.oeis.transform.GreedyConvolutionPower;

/**
 * A106222 Coefficients of g.f. A(x) where 0 &lt;= a(n) &lt;= 4 for all n&gt;1, with initial terms {1,5}, such that A(x)^(1/5) consists entirely of integer coefficients.
 * @author Gregory Morse
 */
public class A106222 extends GreedyConvolutionPower {
  /** Construct the sequence. */
  public A106222() {
    super(5, 0, false);
  }
}
