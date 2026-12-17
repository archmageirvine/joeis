package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012237 arctanh(arctan(arctanh(x)))=x+2/3!*x^3+32/5!*x^5+1168/7!*x^7+80768/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012237 extends EgfSequence {

  /** Construct the sequence. */
  public A012237() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(atan(atanh(x)))")));
  }
}
