package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012200 arctanh(arctan(arcsin(x))) = x + 1/3!*x^3 + 17/5!*x^5 + 393/7!*x^7 + 25601/9!*x^9 + ...
 * @author Sean A. Irvine
 */
public class A012200 extends EgfSequence {

  /** Construct the sequence. */
  public A012200() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(atan(asin(x)))")));
  }
}
