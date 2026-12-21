package irvine.oeis.a302;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A302190 Hurwitz logarithm of natural numbers 1,2,3,4,5,...
 * @author Sean A. Irvine
 */
public class A302190 extends EgfSequence {

  /** Construct the sequence. */
  public A302190() {
    super(0, RationalSeriesEnum.LOG1P.s(Series.createSum("(k+1)*x^k/k!", 1)));
  }
}
