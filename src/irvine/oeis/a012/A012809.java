package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012809 tanh(sec(x)*arctan(x))=x-1/3!*x^3+25/5!*x^5-1209/7!*x^7+68945/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012809 extends EgfSequence {

  /** Construct the sequence. */
  public A012809() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh((sec(x)*atan(x)))")));
  }
}
