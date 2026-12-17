package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012790 tanh(sec(x)*arcsin(x))=x+2/3!*x^3-20/5!*x^5-1104/7!*x^7-23728/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012790 extends EgfSequence {

  /** Construct the sequence. */
  public A012790() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh((sec(x)*asin(x)))")));
  }
}
