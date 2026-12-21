package irvine.oeis.a262;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A262320 Number of ways to select a subset s from an n-set and then partition s into blocks of equal size.
 * @author Sean A. Irvine
 */
public class A262320 extends EgfSequence {

  /** Construct the sequence. */
  public A262320() {
    super(0, SQ.multiply(RationalSeriesEnum.EXP.s(), SQ.add(SQ.one(), Series.createSum("exp(x^k/k!)-1", 1))));
  }
}
