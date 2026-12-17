package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012208 tanh(arctan(arctan(x)))=x-6/3!*x^3+184/5!*x^5-13136/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012208 extends EgfSequence {

  /** Construct the sequence. */
  public A012208() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh(atan(atan(x)))")));
  }
}
