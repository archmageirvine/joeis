package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012767 E.g.f.: arctan(cosh(x)*tan(x))=x+3/3!*x^3-35/5!*x^5-1057/7!*x^7+59865/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012767 extends EgfSequence {

  /** Construct the sequence. */
  public A012767() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((cosh(x)*tan(x)))")));
  }
}
