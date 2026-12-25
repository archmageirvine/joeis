package irvine.oeis.a106;

import irvine.oeis.transform.GreedyConvolutionPower;

/**
 * A106224 Coefficients of g.f. A(x) where 0 &lt;= a(n) &lt;= 5 for all n&gt;1, with initial terms {1,6}, such that A(x)^(1/6) consists entirely of integer coefficients.
 * @author Gregory Morse
 */
public class A106224 extends GreedyConvolutionPower {
  /** Construct the sequence. */
  public A106224() {
    super(6, 0, false);
  }
}
