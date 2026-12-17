package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012095 arctanh(arcsin(arctan(x))) = x + 1/3!*x^3 + 17/5!*x^5 + 225/7!*x^7 + 19745/9!*x^9 + ...
 * @author Sean A. Irvine
 */
public class A012095 extends EgfSequence {

  /** Construct the sequence. */
  public A012095() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(asin(atan(x)))")));
  }
}
