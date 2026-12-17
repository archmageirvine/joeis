package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012088 arcsin(arcsin(arctan(x)))=x+12/5!*x^5-88/7!*x^7+13968/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012088 extends EgfSequence {

  /** Construct the sequence. */
  public A012088() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin(asin(atan(x)))")));
  }
}
