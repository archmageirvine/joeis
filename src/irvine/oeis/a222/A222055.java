package irvine.oeis.a222;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A222055 E.g.f.: exp( Sum_{n&gt;=1} x^(2*n-1) / (n*(2*n-1)) ).
 * @author Gregory Morse
 */
public class A222055 extends EgfSequence {

  /** Construct the sequence. */
  public A222055() {
    super(0, SQ.multiply(SeriesParser.parse("(1+x)/(1-x)"),
      RationalSeriesEnum.EXP.s(SQ.shift(SeriesParser.parse("log(1-x^2)"), -1))));
  }
}
