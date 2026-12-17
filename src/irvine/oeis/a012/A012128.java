package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012128 arcsinh(arcsin(tanh(x)))=x-2/3!*x^3+24/5!*x^5-776/7!*x^7+49536/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012128 extends EgfSequence {

  /** Construct the sequence. */
  public A012128() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh(asin(tanh(x)))")));
  }
}
