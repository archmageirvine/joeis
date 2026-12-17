package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013175 sin(arctanh(x)+arctan(x))=2*x-8/3!*x^3+80/5!*x^5-4160/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013175 extends EgfSequence {

  /** Construct the sequence. */
  public A013175() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((atanh(x)+atan(x)))")));
  }
}
