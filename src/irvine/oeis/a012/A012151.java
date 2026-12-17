package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012151 arcsin(tan(tan(x)))=x+5/3!*x^3+121/5!*x^5+7013/7!*x^7+760465/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012151 extends EgfSequence {

  /** Construct the sequence. */
  public A012151() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin(tan(tan(x)))")));
  }
}
