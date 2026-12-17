package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013046 arcsin(sinh(x)+tan(x))=2*x+11/3!*x^3+425/5!*x^5+46881/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013046 extends EgfSequence {

  /** Construct the sequence. */
  public A013046() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((sinh(x)+tan(x)))")));
  }
}
