package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012139 sinh(arcsin(arctanh(x)))=x+4/3!*x^3+84/5!*x^5+4208/7!*x^7+386064/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012139 extends EgfSequence {

  /** Construct the sequence. */
  public A012139() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh(asin(atanh(x)))")));
  }
}
