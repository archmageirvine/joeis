package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012789 arcsinh(sec(x)*arcsin(x))=x+3/3!*x^3+13/5!*x^5+7/7!*x^7+5465/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012789 extends EgfSequence {

  /** Construct the sequence. */
  public A012789() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((sec(x)*asin(x)))")));
  }
}
