package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012068 sinh(arcsin(arcsin(x)))=x+3/3!*x^3+49/5!*x^5+1963/7!*x^7+146017/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012068 extends EgfSequence {

  /** Construct the sequence. */
  public A012068() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh(asin(asin(x)))")));
  }
}
