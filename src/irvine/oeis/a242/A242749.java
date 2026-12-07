package irvine.oeis.a242;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A242749 G.f. satisfies: A(x) = G(x/A(x)) such that A(x*G(x)) = G(x) = Sum_{n&gt;=0} (n+1)^(n+1)*x^n.
 * @author Sean A. Irvine
 */
public class A242749 extends GfSequence {

  /** Construct the sequence. */
  public A242749() {
    super(0, SQ.divide(SQ.x(), SQ.reversion(Series.createSum("(k^k)*x^k", 1))));
  }
}

