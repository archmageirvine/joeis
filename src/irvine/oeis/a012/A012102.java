package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012102 arctan(arcsin(sinh(x)))=x+4/5!*x^5+192/7!*x^7+9616/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012102 extends EgfSequence {

  /** Construct the sequence. */
  public A012102() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan(asin(sinh(x)))")));
  }
}
