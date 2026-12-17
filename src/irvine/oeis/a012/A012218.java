package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012218 tanh(arctan(arcsinh(x)))=x-5/3!*x^3+129/5!*x^5-7741/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012218 extends EgfSequence {

  /** Construct the sequence. */
  public A012218() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh(atan(asinh(x)))")));
  }
}
