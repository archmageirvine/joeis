package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009808 Expansion of tanh(tan(tan(x))).
 * @author Sean A. Irvine
 */
public class A009808 extends EgfSequence {

  /** Construct the sequence. */
  public A009808() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh(tan(tan(x)))")));
  }
}
