package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012100 arcsin(arcsin(sinh(x)))=x+3/3!*x^3+49/5!*x^5+2187/7!*x^7+186337/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012100 extends EgfSequence {

  /** Construct the sequence. */
  public A012100() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin(asin(sinh(x)))")));
  }
}
