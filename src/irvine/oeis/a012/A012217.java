package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012217 arcsinh(arctan(arcsinh(x)))=x-4/3!*x^3+92/5!*x^5-5216/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012217 extends EgfSequence {

  /** Construct the sequence. */
  public A012217() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh(atan(asinh(x)))")));
  }
}
