package irvine.oeis.a320;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A320591 Expansion of Product_{k&gt;=1} (1 + x^k/(1 + x)^k).
 * @author Sean A. Irvine
 */
public class A320591 extends GfSequence {

  /** Construct the sequence. */
  public A320591() {
    super(0, RationalSeriesEnum.EXP.s(Series.createSum("(-1)^(k+1)*x^k/(k*((1 + x)^k - x^k))", 1)));
  }
}
