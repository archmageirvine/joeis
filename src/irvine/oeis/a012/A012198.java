package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012198 arcsinh(arctan(arcsin(x)))=x-2/3!*x^3+32/5!*x^5-1056/7!*x^7+77696/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012198 extends EgfSequence {

  /** Construct the sequence. */
  public A012198() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh(atan(asin(x)))")));
  }
}
