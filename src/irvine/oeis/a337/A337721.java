package irvine.oeis.a337;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A337721 G.f.: Sum_{n&gt;=0} (1 + x*(1+x)^n)^n * x^n.
 * @author Sean A. Irvine
 */
public class A337721 extends GfSequence {

  /** Construct the sequence. */
  public A337721() {
    super(0, Series.createSum("(1+x)^(k^2) * x^(2*k) / (1 - x*(1+x)^k)^(k+1)", 0, k -> k / 2));
  }
}
