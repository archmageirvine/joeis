package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013344 tan(arcsin(x)-sin(x)) = 2/3!*x^3+8/5!*x^5+226/7!*x^7+15504/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013344 extends EgfSequence {

  /** Construct the sequence. */
  public A013344() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((asin(x)-sin(x)))")));
  }
}
