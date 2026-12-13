package irvine.oeis.a337;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A337745 G.f.: Sum_{n&gt;=0} (1 + x^n*(1+x)^n)^n * x^n.
 * @author Sean A. Irvine
 */
public class A337745 extends GfSequence {

  /** Construct the sequence. */
  public A337745() {
    super(0, Series.createSum("(1+x)^(k^2) * x^(k*(k+1)) / (1 - x^(k+1)*(1+x)^k)^(k+1)", 0));
  }
}
