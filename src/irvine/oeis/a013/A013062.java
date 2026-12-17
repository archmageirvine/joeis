package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013062 sinh(sinh(x)+arctan(x))=2*x+7/3!*x^3+17/5!*x^5+1089/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013062 extends EgfSequence {

  /** Construct the sequence. */
  public A013062() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh((sinh(x)+atan(x)))")));
  }
}
