package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013142 arcsin(tanh(x)+arctan(x))=2*x+4/3!*x^3+168/5!*x^5+13248/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013142 extends EgfSequence {

  /** Construct the sequence. */
  public A013142() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((tanh(x)+atan(x)))")));
  }
}
