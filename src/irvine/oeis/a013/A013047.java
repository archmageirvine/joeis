package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013047 tan(sinh(x)+tan(x))=2*x+19/3!*x^3+769/5!*x^5+67345/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013047 extends EgfSequence {

  /** Construct the sequence. */
  public A013047() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((sinh(x)+tan(x)))")));
  }
}
