package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012808 arcsinh(sec(x)*arctan(x))=x+28/5!*x^5-728/7!*x^7+54416/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012808 extends EgfSequence {

  /** Construct the sequence. */
  public A012808() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((sec(x)*atan(x)))")));
  }
}
