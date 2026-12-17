package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012175 sin(tan(arctanh(x)))=x+3/3!*x^3+41/5!*x^5+1019/7!*x^7+12305/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012175 extends EgfSequence {

  /** Construct the sequence. */
  public A012175() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin(tan(atanh(x)))")));
  }
}
