package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012944 E.g.f.: arctanh(tan(x)+sin(x))=2*x+17/3!*x^3+865/5!*x^5+109007/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012944 extends EgfSequence {

  /** Construct the sequence. */
  public A012944() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((tan(x)+sin(x)))")));
  }
}
