package irvine.oeis.a224;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A224899 E.g.f.: Sum_{n&gt;=0} sinh(n*x)^n.
 * @author Sean A. Irvine
 */
public class A224899 extends EgfSequence {

  /** Construct the sequence. */
  public A224899() {
    super(0, Series.createSum("exp(-k^2*x) * (exp(2*k*x) - 1)^k / 2^k", 0));
  }
}
