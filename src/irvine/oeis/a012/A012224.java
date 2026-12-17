package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012224 arctan(arctan(tanh(x)))=x-6/3!*x^3+184/5!*x^5-13584/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012224 extends EgfSequence {

  /** Construct the sequence. */
  public A012224() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan(atan(tanh(x)))")));
  }
}
