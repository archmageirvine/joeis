package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013173 arctan(arctanh(x)+tan(x))=2*x-12/3!*x^3+488/5!*x^5-48608/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013173 extends EgfSequence {

  /** Construct the sequence. */
  public A013173() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((atanh(x)+tan(x)))")));
  }
}
