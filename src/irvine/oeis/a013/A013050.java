package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013050 sinh(sinh(x)+tan(x))=2*x+11/3!*x^3+169/5!*x^5+4769/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013050 extends EgfSequence {

  /** Construct the sequence. */
  public A013050() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh((sinh(x)+tan(x)))")));
  }
}
