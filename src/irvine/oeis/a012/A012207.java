package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012207 arcsinh(arctan(arctan(x)))=x-5/3!*x^3+137/5!*x^5-9141/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012207 extends EgfSequence {

  /** Construct the sequence. */
  public A012207() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh(atan(atan(x)))")));
  }
}
