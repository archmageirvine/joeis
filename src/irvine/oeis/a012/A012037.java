package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012037 arctan(sin(arcsinh(x)))=x-4/3!*x^3+84/5!*x^5-4320/7!*x^7+410640/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012037 extends EgfSequence {

  /** Construct the sequence. */
  public A012037() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan(sin(asinh(x)))")));
  }
}
