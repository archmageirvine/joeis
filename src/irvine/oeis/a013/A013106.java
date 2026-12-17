package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013106 tan(arcsinh(x)+arctan(x))=2*x+13/3!*x^3+305/5!*x^5+15055/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013106 extends EgfSequence {

  /** Construct the sequence. */
  public A013106() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((asinh(x)+atan(x)))")));
  }
}
