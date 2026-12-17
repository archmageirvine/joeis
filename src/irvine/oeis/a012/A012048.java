package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012048 arctanh(sin(tanh(x)))=x-1/3!*x^3+1/5!*x^5+55/7!*x^7-2207/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012048 extends EgfSequence {

  /** Construct the sequence. */
  public A012048() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(sin(tanh(x)))")));
  }
}
