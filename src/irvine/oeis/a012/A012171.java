package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012171 arctanh(tan(tanh(x)))=x+2/3!*x^3+16/5!*x^5+496/7!*x^7+24064/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012171 extends EgfSequence {

  /** Construct the sequence. */
  public A012171() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(tan(tanh(x)))")));
  }
}
