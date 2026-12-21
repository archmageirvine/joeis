package irvine.oeis.a320;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A320419 E.g.f.: Sum_{n&gt;=0} 2^n * sinh(n*x)^n.
 * @author Sean A. Irvine
 */
public class A320419 extends EgfSequence {

  /** Construct the sequence. */
  public A320419() {
    super(0, Series.createSum("exp(k^2*x) * (1 - exp(-2*k*x))^k", 0));
  }
}
