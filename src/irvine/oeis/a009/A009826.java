package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009826 Expansion of tanh(x)*cos(tan(x)).
 * @author Sean A. Irvine
 */
public class A009826 extends EgfSequence {

  /** Construct the sequence. */
  public A009826() {
    super(0, 2, SQ.diff(SeriesParser.parse("(cos(tan(x))*tanh(x))")));
  }
}
