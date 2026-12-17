package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012836 arcsinh(sec(x)*tanh(x))=x+20/5!*x^5-280/7!*x^7+18000/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012836 extends EgfSequence {

  /** Construct the sequence. */
  public A012836() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((sec(x)*tanh(x)))")));
  }
}
