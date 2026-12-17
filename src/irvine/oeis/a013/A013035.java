package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013035 tan(sinh(x)+arcsin(x))=2*x+18/3!*x^3+682/5!*x^5+55762/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013035 extends EgfSequence {

  /** Construct the sequence. */
  public A013035() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((sinh(x)+asin(x)))")));
  }
}
