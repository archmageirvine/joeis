package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012226 arcsinh(arctan(tanh(x)))=x-5/3!*x^3+129/5!*x^5-8189/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012226 extends EgfSequence {

  /** Construct the sequence. */
  public A012226() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh(atan(tanh(x)))")));
  }
}
