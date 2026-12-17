package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012117 arcsinh(arcsin(arcsinh(x)))=x-1/3!*x^3+17/5!*x^5-449/7!*x^7+30113/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012117 extends EgfSequence {

  /** Construct the sequence. */
  public A012117() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh(asin(asinh(x)))")));
  }
}
