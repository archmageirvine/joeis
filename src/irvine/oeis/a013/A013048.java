package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013048 arctan(sinh(x)+tan(x))=2*x-13/3!*x^3+545/5!*x^5-56943/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013048 extends EgfSequence {

  /** Construct the sequence. */
  public A013048() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((sinh(x)+tan(x)))")));
  }
}
