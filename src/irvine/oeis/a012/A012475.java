package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012475 a(n) = (2*n+1) [x^(2*n+1)] arctan(cos(x)*sin(x)).
 * @author Sean A. Irvine
 */
public class A012475 extends EgfSequence {

  /** Construct the sequence. */
  public A012475() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((cos(x)*sin(x)))")));
  }
}
