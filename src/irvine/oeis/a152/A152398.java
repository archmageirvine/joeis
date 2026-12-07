package irvine.oeis.a152;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A152398 The q-exponential of x, e_q(x,q), evaluated at q = -x.
 * @author Sean A. Irvine
 */
public class A152398 extends GfSequence {

  /** Construct the sequence. */
  public A152398() {
    super(0, RationalSeriesEnum.EXP.s(Series.createSum("x^k*(1+x)^k/(1-(-x)^k)/k", 1)));
  }
}

