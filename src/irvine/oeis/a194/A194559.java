package irvine.oeis.a194;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A194559 E.g.f.: exp( Sum_{n&gt;=1} G_n(x)^n/n ) where G_n(x) = x + x*G_n(x)^n.
 * @author Sean A. Irvine
 */
public class A194559 extends EgfSequence {

  /** Construct the sequence. */
  public A194559() {
    super(0, RationalSeriesEnum.EXP.s(Series.createSum("reversion(x/(1+x^k))^k/k", 1)));
  }
}
