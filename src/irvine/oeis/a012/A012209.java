package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012209 arctanh(arctan(arctan(x)))=x-2/3!*x^3+32/5!*x^5-1392/7!*x^7+118400/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012209 extends EgfSequence {

  /** Construct the sequence. */
  public A012209() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(atan(atan(x)))")));
  }
}
