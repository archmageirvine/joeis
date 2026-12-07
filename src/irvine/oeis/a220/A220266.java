package irvine.oeis.a220;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A220266 G.f.: Sum_{n&gt;=1} (2*(1+x)^n - 1) * ((1+x)^n - 1)^(n-1).
 * @author Sean A. Irvine
 */
public class A220266 extends GfSequence {

  /** Construct the sequence. */
  public A220266() {
    super(0, SQ.add(SQ.one(), Series.createSum("2*(2*(1+x)^(2*k) - 1) * ((1+x)^(2*k) - 1)^(2*k-1)", 1)));
  }
}

