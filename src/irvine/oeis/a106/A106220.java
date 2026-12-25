package irvine.oeis.a106;

import irvine.oeis.transform.GreedyConvolutionPower;

/**
 * A106220 Coefficients of g.f. A(x) where 0 &lt;= a(n) &lt;= 3 for all n&gt;1, with initial terms {1,4}, such that A(x)^(1/4) consists entirely of integer coefficients.
 * @author Gregory Morse
 */
public class A106220 extends GreedyConvolutionPower {
  /** Construct the sequence. */
  public A106220() {
    super(4, 0, false);
  }
}
