package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013088 arctan(arcsinh(x)+arcsin(x))=2*x-16/3!*x^3+786/5!*x^5-95184/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013088 extends EgfSequence {

  /** Construct the sequence. */
  public A013088() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((asinh(x)+asin(x)))")));
  }
}
