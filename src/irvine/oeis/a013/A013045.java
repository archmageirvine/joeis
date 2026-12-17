package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013045 sin(sinh(x)+tan(x))=2*x-5/3!*x^3-71/5!*x^5-863/7!*x^7-11207/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013045 extends EgfSequence {

  /** Construct the sequence. */
  public A013045() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((sinh(x)+tan(x)))")));
  }
}
