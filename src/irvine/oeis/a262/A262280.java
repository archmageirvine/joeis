package irvine.oeis.a262;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A249409 exp(x) * Sum_{k>=1} (exp(x^k/k!)-1)
 * @author Sean A. Irvine
 */
public class A262280 extends EgfSequence {

  /** Construct the sequence. */
  public A262280() {
    super(0, SQ.multiply(RationalSeriesEnum.EXP.s(), Series.createSum("exp(x^k/k!)-1", 1)));
  }
}
