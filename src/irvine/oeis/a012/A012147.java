package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012147 arctanh(tan(sin(x)))=x+3/3!*x^3+41/5!*x^5+1467/7!*x^7+100625/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012147 extends EgfSequence {

  /** Construct the sequence. */
  public A012147() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(tan(sin(x)))")));
  }
}
