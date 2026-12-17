package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013094 tan(arcsinh(x)+tan(x))=2*x+17/3!*x^3+617/5!*x^5+48303/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013094 extends EgfSequence {

  /** Construct the sequence. */
  public A013094() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((asinh(x)+tan(x)))")));
  }
}
