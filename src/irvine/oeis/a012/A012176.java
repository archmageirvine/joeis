package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012176 arcsin(tan(arctanh(x)))=x+5/3!*x^3+129/5!*x^5+7965/7!*x^7+910785/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012176 extends EgfSequence {

  /** Construct the sequence. */
  public A012176() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin(tan(atanh(x)))")));
  }
}
