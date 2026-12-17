package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012093 arcsinh(arcsin(arctan(x)))=x-2/3!*x^3+32/5!*x^5-1224/7!*x^7+89984/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012093 extends EgfSequence {

  /** Construct the sequence. */
  public A012093() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh(asin(atan(x)))")));
  }
}
