package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012942 arcsinh(tan(x)+sin(x))=2*x-7/3!*x^3+265/5!*x^5-25057/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012942 extends EgfSequence {

  /** Construct the sequence. */
  public A012942() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((tan(x)+sin(x)))")));
  }
}
