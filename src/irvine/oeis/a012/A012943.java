package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012943 tanh(tan(x)+sin(x))=2*x-15/3!*x^3+449/5!*x^5-28721/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012943 extends EgfSequence {

  /** Construct the sequence. */
  public A012943() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh((tan(x)+sin(x)))")));
  }
}
