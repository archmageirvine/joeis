package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012227 tanh(arctan(tanh(x)))=x-6/3!*x^3+176/5!*x^5-12016/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012227 extends EgfSequence {

  /** Construct the sequence. */
  public A012227() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh(atan(tanh(x)))")));
  }
}
