package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012152 arctanh(tan(tan(x)))=x+6/3!*x^3+176/5!*x^5+12240/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012152 extends EgfSequence {

  /** Construct the sequence. */
  public A012152() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(tan(tan(x)))")));
  }
}
