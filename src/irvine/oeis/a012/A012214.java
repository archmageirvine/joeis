package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012214 arcsin(arctan(arcsinh(x)))=x-2/3!*x^3+32/5!*x^5-1280/7!*x^7+96896/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012214 extends EgfSequence {

  /** Construct the sequence. */
  public A012214() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin(atan(asinh(x)))")));
  }
}
