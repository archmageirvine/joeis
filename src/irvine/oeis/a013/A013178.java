package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013178 arctan(arctanh(x)+arctan(x))=2*x-16/3!*x^3+816/5!*x^5-100224/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013178 extends EgfSequence {

  /** Construct the sequence. */
  public A013178() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((atanh(x)+atan(x)))")));
  }
}
