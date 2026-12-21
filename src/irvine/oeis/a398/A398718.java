package irvine.oeis.a398;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A398718 Number of right-Euclidean relations on an n-element labeled set.
 * @author Sean A. Irvine
 */
public class A398718 extends EgfSequence {

  /** Construct the sequence. */
  public A398718() {
    super(0, RationalSeriesEnum.EXP.s(SQ.add(SQ.x(), Series.createSum("x^k*exp((2^k-1)*x)/k!", 1))));
  }
}
