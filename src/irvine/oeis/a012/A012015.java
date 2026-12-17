package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012015 arcsinh(sin(tan(x)))=x-4/5!*x^5-192/7!*x^7-7600/9!*x^9-507136/11!*x^11...
 * @author Sean A. Irvine
 */
public class A012015 extends EgfSequence {

  /** Construct the sequence. */
  public A012015() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh(sin(tan(x)))")));
  }
}
