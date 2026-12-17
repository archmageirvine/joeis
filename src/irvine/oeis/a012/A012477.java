package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012477 a(n) = (2*n+1) [x^(2*n+1)] arctanh(cos(x)*sin(x)).
 * @author Sean A. Irvine
 */
public class A012477 extends EgfSequence {

  /** Construct the sequence. */
  public A012477() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((cos(x)*sin(x)))")));
  }
}
