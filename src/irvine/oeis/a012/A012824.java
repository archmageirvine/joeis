package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012824 tan(sec(x)*arcsinh(x))=x+4/3!*x^3+80/5!*x^5+3176/7!*x^7+240128/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012824 extends EgfSequence {

  /** Construct the sequence. */
  public A012824() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((sec(x)*asinh(x)))")));
  }
}
