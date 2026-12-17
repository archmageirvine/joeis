package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012076 arcsin(arcsin(tan(x)))=x+4/3!*x^3+84/5!*x^5+4488/7!*x^7+458448/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012076 extends EgfSequence {

  /** Construct the sequence. */
  public A012076() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin(asin(tan(x)))")));
  }
}
