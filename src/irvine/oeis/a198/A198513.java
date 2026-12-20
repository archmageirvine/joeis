package irvine.oeis.a198;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A198513 E.g.f.: Sum_{n&gt;=0} sinh(n*x)^n/n!.
 * @author Sean A. Irvine
 */
public class A198513 extends EgfSequence {

  /** Construct the sequence. */
  public A198513() {
    super(0, Series.createSum("exp(-k^2*x) * (exp(2*k*x) - 1)^k / (2^k*k!)", 0));
  }
}
