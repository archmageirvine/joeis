package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012992 tanh(arctan(x)+arcsin(x))=2*x-17/3!*x^3+625/5!*x^5-50095/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012992 extends EgfSequence {

  /** Construct the sequence. */
  public A012992() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh((atan(x)+asin(x)))")));
  }
}
