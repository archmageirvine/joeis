package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012130 arctanh(arcsin(tanh(x)))=x+1/3!*x^3+9/5!*x^5+169/7!*x^7+6513/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012130 extends EgfSequence {

  /** Construct the sequence. */
  public A012130() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(asin(tanh(x)))")));
  }
}
