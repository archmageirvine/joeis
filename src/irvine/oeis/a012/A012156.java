package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012156 arctanh(tan(sinh(x)))=x+5/3!*x^3+121/5!*x^5+7069/7!*x^7+763057/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012156 extends EgfSequence {

  /** Construct the sequence. */
  public A012156() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(tan(sinh(x)))")));
  }
}
