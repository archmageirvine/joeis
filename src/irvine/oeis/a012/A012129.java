package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012129 tanh(arcsin(tanh(x)))=x-3/3!*x^3+41/5!*x^5-1243/7!*x^7+65681/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012129 extends EgfSequence {

  /** Construct the sequence. */
  public A012129() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh(asin(tanh(x)))")));
  }
}
