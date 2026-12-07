package irvine.oeis.a188;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.GfSequence;

/**
 * A188288 In lunar arithmetic in base 2, the number of divisors of the number 11...1101 (n digits, the binary expansion of 2^n-3).
 * @author Sean A. Irvine
 */
public class A188288 extends GfSequence {

  /** Construct the sequence. */
  public A188288() {
    super(0, SQ.add(SQ.x(), SQ.add(SeriesParser.parse("x^3/(1-x)"), Series.createSum("x^k*(1-x)^2/(1-2*x+x^(k-1)-x^k+x^(k+2))", 3))));
  }
}

