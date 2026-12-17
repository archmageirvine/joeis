package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013432 tan(arctanh(x)-arcsin(x)) = 1/3!*x^3 + 15/5!*x^5 + 495/7!*x^7 + 29855/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013432 extends EgfSequence {

  /** Construct the sequence. */
  public A013432() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((atanh(x)-asin(x)))")));
  }
}
