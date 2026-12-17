package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012987 arcsin(arctan(x)+arcsin(x))=2*x+7/3!*x^3+281/5!*x^5+26177/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012987 extends EgfSequence {

  /** Construct the sequence. */
  public A012987() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((atan(x)+asin(x)))")));
  }
}
