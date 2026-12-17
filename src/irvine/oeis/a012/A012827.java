package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012827 sinh(sec(x)*arcsinh(x))=x+3/3!*x^3+45/5!*x^5+1071/7!*x^7+56697/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012827 extends EgfSequence {

  /** Construct the sequence. */
  public A012827() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh((sec(x)*asinh(x)))")));
  }
}
