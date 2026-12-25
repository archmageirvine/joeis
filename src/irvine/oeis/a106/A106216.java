package irvine.oeis.a106;

import irvine.oeis.transform.GreedyConvolutionPower;

/**
 * A106216 Coefficients of g.f. A(x) where 0 &lt;= a(n) &lt;= 2 for all n&gt;1, with initial terms {1,3}, such that A(x)^(1/3) consists entirely of integer coefficients.
 * @author Gregory Morse
 */
public class A106216 extends GreedyConvolutionPower {
  /** Construct the sequence. */
  public A106216() {
    super(3, 0, false);
  }
}
