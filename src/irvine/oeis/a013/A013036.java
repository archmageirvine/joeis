package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013036 arctan(sinh(x)+arcsin(x))=2*x-14/3!*x^3+618/5!*x^5-67854/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013036 extends EgfSequence {

  /** Construct the sequence. */
  public A013036() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((sinh(x)+asin(x)))")));
  }
}
