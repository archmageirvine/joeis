package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012215 arctan(arctan(arcsinh(x)))=x-5/3!*x^3+137/5!*x^5-9029/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012215 extends EgfSequence {

  /** Construct the sequence. */
  public A012215() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan(atan(asinh(x)))")));
  }
}
