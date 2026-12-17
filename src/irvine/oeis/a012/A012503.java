package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012503 arcsinh(cos(x)*arctan(x))=x-6/3!*x^3+108/5!*x^5-5880/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012503 extends EgfSequence {

  /** Construct the sequence. */
  public A012503() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((cos(x)*atan(x)))")));
  }
}
