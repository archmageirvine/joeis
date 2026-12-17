package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012980 tanh(arctan(x)+sin(x))=2*x-19/3!*x^3+777/5!*x^5-69137/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012980 extends EgfSequence {

  /** Construct the sequence. */
  public A012980() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh((atan(x)+sin(x)))")));
  }
}
