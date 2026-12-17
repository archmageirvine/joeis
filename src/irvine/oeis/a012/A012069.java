package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012069 arcsinh(arcsin(arcsin(x)))=x+1/3!*x^3+17/5!*x^5+561/7!*x^7+39521/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012069 extends EgfSequence {

  /** Construct the sequence. */
  public A012069() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh(asin(asin(x)))")));
  }
}
