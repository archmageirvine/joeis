package irvine.oeis.a403;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A403207 Expansion of Sum_{n&gt;=0} q^(4*(2*n+1)) * Product_{j&gt;=1} ((1 - q^(2*n+2*j))*(1 - q^(2*n+2*j+2)) / (1 - q^(2*n+2*j-1))^2).
 * @author Sean A. Irvine
 */
public class A403207 extends GfSequence {

  /** Construct the sequence. */
  public A403207() {
    super(4, SQ.divide(SQ.shift(Series.createSum("x^k * (1-x^(2*k+2))*(1-x^(2*k+4))*(1-x^(2*k+6)) / ((1-x^(2*k+3))*(1-x^(2*k+5))*(1-x^(2*k+7)))", 0), 4), SQ.oneMinusXToTheN(1)));
  }
}

