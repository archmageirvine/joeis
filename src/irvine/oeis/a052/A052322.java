package irvine.oeis.a052;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A052322 Number of labeled rooted trees with a forbidden limb of length 3.
 * @author Sean A. Irvine
 */
public class A052322 extends EgfSequence {

  /** Construct the sequence. */
  public A052322() {
    super(1, SQ.substitute(SeriesParser.parse("reversion(x*exp(-x))"), SeriesParser.parse("x*exp(-x^3)")));
  }
}
