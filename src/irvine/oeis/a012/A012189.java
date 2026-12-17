package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012189 arcsinh(arctan(sin(x)))=x-4/3!*x^3+84/5!*x^5-4488/7!*x^7+450768/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012189 extends EgfSequence {

  /** Construct the sequence. */
  public A012189() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh(atan(sin(x)))")));
  }
}
