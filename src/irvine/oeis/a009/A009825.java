package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009825 Expansion of tanh(x)*cos(sin(x)).
 * @author Sean A. Irvine
 */
public class A009825 extends EgfSequence {

  /** Construct the sequence. */
  public A009825() {
    super(0, 2, SQ.diff(SeriesParser.parse("(cos(sin(x))*tanh(x))")));
  }
}
