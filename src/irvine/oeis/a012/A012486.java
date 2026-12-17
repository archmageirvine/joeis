package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012486 sinh(cos(x)*arcsin(x))=x-1/3!*x^3-15/5!*x^5+359/7!*x^7+3713/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012486 extends EgfSequence {

  /** Construct the sequence. */
  public A012486() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh((cos(x)*asin(x)))")));
  }
}
