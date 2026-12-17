package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013353 tan(tan(x)-sin(x)) = 3/3!*x^3 + 15/5!*x^5 + 273/7!*x^7 + 23055/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013353 extends EgfSequence {

  /** Construct the sequence. */
  public A013353() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((tan(x)-sin(x)))")));
  }
}
