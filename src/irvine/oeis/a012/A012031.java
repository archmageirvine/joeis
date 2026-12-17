package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012031 arcsinh(sin(sinh(x)))=x-1/3!*x^3+1/5!*x^5-113/7!*x^7+4033/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012031 extends EgfSequence {

  /** Construct the sequence. */
  public A012031() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh(sin(sinh(x)))")));
  }
}
