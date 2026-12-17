package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012228 arctanh(arctan(tanh(x)))=x-2/3!*x^3+24/5!*x^5-944/7!*x^7+77952/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012228 extends EgfSequence {

  /** Construct the sequence. */
  public A012228() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(atan(tanh(x)))")));
  }
}
