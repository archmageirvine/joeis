package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013058 arcsin(sinh(x)+arctan(x))=2*x+7/3!*x^3+273/5!*x^5+25281/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013058 extends EgfSequence {

  /** Construct the sequence. */
  public A013058() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((sinh(x)+atan(x)))")));
  }
}
