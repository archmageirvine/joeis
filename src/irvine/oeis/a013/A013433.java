package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013433 -arctan(arcsin(x)-arctanh(x))=1/3!*x^3+15/5!*x^5+495/7!*x^7+28735/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013433 extends EgfSequence {

  /** Construct the sequence. */
  public A013433() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((atanh(x)-asin(x)))")));
  }
}
