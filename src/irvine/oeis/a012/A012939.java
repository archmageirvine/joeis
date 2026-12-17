package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012939 Expansion of e.g.f.: tan(tan(x)+sin(x))=2*x+17/3!*x^3+609/5!*x^5+47183/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012939 extends EgfSequence {

  /** Construct the sequence. */
  public A012939() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((tan(x)+sin(x)))")));
  }
}
