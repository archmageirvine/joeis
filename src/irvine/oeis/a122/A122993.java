package irvine.oeis.a122;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A122993 Expansion of g.f.: A(x) = Product_{n&gt;=0} 1/( 1 - x/(1-x)^n )^( 1/2^(n+1) ).
 * @author Sean A. Irvine
 */
public class A122993 extends GfSequence {

  /** Construct the sequence. */
  public A122993() {
    super(0, RationalSeriesEnum.EXP.s(Series.createSum("x^k / (k*(2 - 1/(1-x)^k))", 1)));
  }
}

