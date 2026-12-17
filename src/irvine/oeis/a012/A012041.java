package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012041 tanh(sin(arcsinh(x)))=x-4/3!*x^3+76/5!*x^5-3312/7!*x^7+255952/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012041 extends EgfSequence {

  /** Construct the sequence. */
  public A012041() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh(sin(asinh(x)))")));
  }
}
