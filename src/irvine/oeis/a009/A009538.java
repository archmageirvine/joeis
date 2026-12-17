package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009538 Expansion of sin(x)*cosh(sin(x)).
 * @author Sean A. Irvine
 */
public class A009538 extends EgfSequence {

  /** Construct the sequence. */
  public A009538() {
    super(0, 2, SQ.diff(SeriesParser.parse("(cosh(sin(x))*sin(x))")));
  }
}
