package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012955 tanh(tan(x)+arcsin(x))=2*x-13/3!*x^3+297/5!*x^5-14159/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012955 extends EgfSequence {

  /** Construct the sequence. */
  public A012955() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh((tan(x)+asin(x)))")));
  }
}
