package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012105 arcsinh(arcsin(sinh(x)))=x+1/3!*x^3+9/5!*x^5+337/7!*x^7+20433/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012105 extends EgfSequence {

  /** Construct the sequence. */
  public A012105() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh(asin(sinh(x)))")));
  }
}
