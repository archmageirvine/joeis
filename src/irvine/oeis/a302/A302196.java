package irvine.oeis.a302;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A302196 Hurwitz logarithm of triangular numbers [1,3,6,10,15,...].
 * @author Sean A. Irvine
 */
public class A302196 extends EgfSequence {

  /** Construct the sequence. */
  public A302196() {
    super(0, RationalSeriesEnum.LOG1P.s(Series.createSum("((k+1)*(k+2)/2)*x^k/k!", 1)));
  }
}
