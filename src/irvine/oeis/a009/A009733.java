package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009733 Expansion of tan(x)*cosh(tan(x)).
 * @author Sean A. Irvine
 */
public class A009733 extends EgfSequence {

  /** Construct the sequence. */
  public A009733() {
    super(0, 2, SQ.diff(SeriesParser.parse("(cosh(tan(x))*tan(x))")));
  }
}
