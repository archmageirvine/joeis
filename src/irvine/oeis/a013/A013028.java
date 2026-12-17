package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013028 tan(sinh(x)+sin(x))=2*x+16/3!*x^3+514/5!*x^5+35152/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013028 extends EgfSequence {

  /** Construct the sequence. */
  public A013028() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((sinh(x)+sin(x)))")));
  }
}
