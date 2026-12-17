package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012116 sinh(arcsin(arcsinh(x)))=x+1/3!*x^3+9/5!*x^5+113/7!*x^7+6993/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012116 extends EgfSequence {

  /** Construct the sequence. */
  public A012116() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh(asin(asinh(x)))")));
  }
}
