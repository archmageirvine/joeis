package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012815 arcsin(sec(x)*sinh(x))=x+5/3!*x^3+85/5!*x^5+3985/7!*x^7+379625/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012815 extends EgfSequence {

  /** Construct the sequence. */
  public A012815() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((sec(x)*sinh(x)))")));
  }
}
