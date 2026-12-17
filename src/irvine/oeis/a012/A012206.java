package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012206 sinh(arctan(arctan(x)))=x-3/3!*x^3+49/5!*x^5-1859/7!*x^7+119617/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012206 extends EgfSequence {

  /** Construct the sequence. */
  public A012206() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh(atan(atan(x)))")));
  }
}
