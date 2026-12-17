package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012488 tanh(cos(x)*arcsin(x))=x-4/3!*x^3+60/5!*x^5-2056/7!*x^7+127376/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012488 extends EgfSequence {

  /** Construct the sequence. */
  public A012488() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh((cos(x)*asin(x)))")));
  }
}
