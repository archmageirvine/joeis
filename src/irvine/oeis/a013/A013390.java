package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013390 tan(arctanh(x)-sin(x)) = 3/3!*x^3 + 23/5!*x^5 + 721/7!*x^7 + 55439/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013390 extends EgfSequence {

  /** Construct the sequence. */
  public A013390() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((atanh(x)-sin(x)))")));
  }
}
