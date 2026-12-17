package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013060 arctan(sinh(x)+arctan(x))=2*x-17/3!*x^3+873/5!*x^5-110799/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013060 extends EgfSequence {

  /** Construct the sequence. */
  public A013060() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((sinh(x)+atan(x)))")));
  }
}
