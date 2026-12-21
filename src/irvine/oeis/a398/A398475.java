package irvine.oeis.a398;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A398475 Number of right-Euclidean relations on an n-element labeled set having no isolated nonreflexive elements.
 * @author Sean A. Irvine
 */
public class A398475 extends EgfSequence {

  /** Construct the sequence. */
  public A398475() {
    super(0, RationalSeriesEnum.EXP.s(Series.createSum("x^k*exp((2^k-1)*x)/k!", 1)));
  }
}
