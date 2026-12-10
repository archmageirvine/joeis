package irvine.oeis.a320;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A320590 Expansion of Product_{k&gt;=1} 1/(1 - x^k/(1 + x)^k).
 * @author Sean A. Irvine
 */
public class A320590 extends GfSequence {

  /** Construct the sequence. */
  public A320590() {
    super(0, RationalSeriesEnum.EXP.s(Series.createSum("x^k/(k*((1 + x)^k - x^k))", 1)));
  }
}
