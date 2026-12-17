package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013057 sin(sinh(x)+arctan(x))=2*x-9/3!*x^3+97/5!*x^5-3647/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013057 extends EgfSequence {

  /** Construct the sequence. */
  public A013057() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((sinh(x)+atan(x)))")));
  }
}
