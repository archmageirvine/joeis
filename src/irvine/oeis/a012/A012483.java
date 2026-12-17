package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012483 E.g.f.: tan(cos(x)*arcsin(x))=x-20/5!*x^5-56/7!*x^7+20112/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012483 extends EgfSequence {

  /** Construct the sequence. */
  public A012483() {
    super(1, 2, SQ.integrate(SeriesParser.parse("tan((cos(x)*asin(x)))")));
  }
}
