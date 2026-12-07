package irvine.oeis.a136;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A136653 G.f.: A(x) satisfies: coefficient of x^n in A(x)^(n+1)/(n+1) = 2^(n*(n-1)/2).
 * @author Sean A. Irvine
 */
public class A136653 extends GfSequence {

  /** Construct the sequence. */
  public A136653() {
    super(0, SQ.divide(SQ.x(), SQ.reversion(SQ.shift(Series.createSum("2^(k*(k-1)/2)*x^k", 0), 1))));
  }
}

