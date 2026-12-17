package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013039 tanh(sinh(x)+arcsin(x))=2*x-14/3!*x^3+362/5!*x^5-19470/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013039 extends EgfSequence {

  /** Construct the sequence. */
  public A013039() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh((sinh(x)+asin(x)))")));
  }
}
