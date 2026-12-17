package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012990 sinh(arctan(x)+arcsin(x))=2*x+7/3!*x^3+25/5!*x^5+1985/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012990 extends EgfSequence {

  /** Construct the sequence. */
  public A012990() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh((atan(x)+asin(x)))")));
  }
}
