package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013410 Coefficient of x^(2n+1)/(2n+1)! in arctan(arcsin(x)-arctan(x))=3/3!*x^3-15/5!*x^5+945/7!*x^7-44415/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013410 extends EgfSequence {

  /** Construct the sequence. */
  public A013410() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((asin(x)-atan(x)))")));
  }
}
