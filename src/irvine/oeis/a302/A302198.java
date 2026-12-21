package irvine.oeis.a302;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A302198 Hurwitz logarithm of squares [1,4,9,16,...].
 * @author Sean A. Irvine
 */
public class A302198 extends EgfSequence {

  /** Construct the sequence. */
  public A302198() {
    super(0, RationalSeriesEnum.LOG1P.s(Series.createSum("(k+1)^2*x^k/k!", 1)));
  }
}
