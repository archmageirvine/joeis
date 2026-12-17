package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013176 arcsin(arctanh(x)+arctan(x))=2*x+8/3!*x^3+336/5!*x^5+32832/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013176 extends EgfSequence {

  /** Construct the sequence. */
  public A013176() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((atanh(x)+atan(x)))")));
  }
}
