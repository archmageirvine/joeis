package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012177 tan(tan(arctanh(x)))=x+6/3!*x^3+176/5!*x^5+11792/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012177 extends EgfSequence {

  /** Construct the sequence. */
  public A012177() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(tan(atanh(x)))")));
  }
}
