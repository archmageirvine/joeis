package irvine.oeis.a221;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A221077 E.g.f.: Sum_{n&gt;=0} tanh(n*x)^n.
 * @author Sean A. Irvine
 */
public class A221077 extends EgfSequence {

  /** Construct the sequence. */
  public A221077() {
    super(0, Series.createSum("(exp(2*k*x) - 1)^k / (exp(2*k*x) + 1)^k", 0));
  }
}
