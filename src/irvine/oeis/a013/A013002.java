package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013002 sinh(arctan(x)+tan(x))=2*x+8/3!*x^3+72/5!*x^5+3040/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013002 extends EgfSequence {

  /** Construct the sequence. */
  public A013002() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh((atan(x)+tan(x)))")));
  }
}
