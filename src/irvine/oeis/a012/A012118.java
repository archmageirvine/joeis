package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012118 tanh(arcsin(arcsinh(x)))=x-2/3!*x^3+24/5!*x^5-664/7!*x^7+36096/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012118 extends EgfSequence {

  /** Construct the sequence. */
  public A012118() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh(asin(asinh(x)))")));
  }
}
