package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012500 arctan(cos(x)*arctan(x))=x-7/3!*x^3+173/5!*x^5-11779/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012500 extends EgfSequence {

  /** Construct the sequence. */
  public A012500() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((cos(x)*atan(x)))")));
  }
}
