package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012804 tan(sec(x)*arctan(x))=x+3/3!*x^3+65/5!*x^5+2051/7!*x^7+154209/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012804 extends EgfSequence {

  /** Construct the sequence. */
  public A012804() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((sec(x)*atan(x)))")));
  }
}
