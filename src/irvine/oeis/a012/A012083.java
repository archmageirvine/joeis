package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012083 arctanh(arcsin(tan(x)))=x+5/3!*x^3+129/5!*x^5+8133/7!*x^7+949281/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012083 extends EgfSequence {

  /** Construct the sequence. */
  public A012083() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(asin(tan(x)))")));
  }
}
