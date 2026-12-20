package irvine.oeis.a211;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A211209 E.g.f.: Sum_{n&gt;=0} cosh(n*x) * tanh(x)^n.
 * @author Sean A. Irvine
 */
public class A211209 extends EgfSequence {

  /** Construct the sequence. */
  public A211209() {
    super(0, Series.createSum("(exp(k*x) + exp(-k*x))/2 * (exp(2*x)-1)^k / (exp(2*x)+1)^k", 0));
  }
}
