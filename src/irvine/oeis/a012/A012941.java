package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012941 sinh(tan(x)+sin(x))=2*x+9/3!*x^3+89/5!*x^5+2527/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012941 extends EgfSequence {

  /** Construct the sequence. */
  public A012941() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh((tan(x)+sin(x)))")));
  }
}
