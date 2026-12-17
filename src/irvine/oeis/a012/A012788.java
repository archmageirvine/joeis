package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012788 sinh(sec(x)*arcsin(x))=x+5/3!*x^3+85/5!*x^5+3201/7!*x^7+204905/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012788 extends EgfSequence {

  /** Construct the sequence. */
  public A012788() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh((sec(x)*asin(x)))")));
  }
}
