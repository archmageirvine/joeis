package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012953 sinh(tan(x)+arcsin(x))=2*x+11/3!*x^3+177/5!*x^5+5665/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012953 extends EgfSequence {

  /** Construct the sequence. */
  public A012953() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh((tan(x)+asin(x)))")));
  }
}
