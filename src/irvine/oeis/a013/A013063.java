package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013063 tanh(sinh(x)+arctan(x))=2*x-17/3!*x^3+617/5!*x^5-48975/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013063 extends EgfSequence {

  /** Construct the sequence. */
  public A013063() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh((sinh(x)+atan(x)))")));
  }
}
